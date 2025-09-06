package com.mooi.service.business.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mooi.service.business.dto.menu.MenuCreateRequest;
import com.mooi.service.business.dto.menu.MenuDto;
import com.mooi.service.business.model.business.Business;
import com.mooi.service.business.model.business.BusinessBranches;
import com.mooi.service.business.model.business.BusinessMenu;
import com.mooi.service.business.model.business.BusinessMenuBranch;
import com.mooi.service.business.repository.negocio.BusinessBranchesRepository;
import com.mooi.service.business.repository.negocio.BusinessMenuBranchRepository;
import com.mooi.service.business.repository.negocio.BusinessMenuRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class MenuService {

    private static final Logger log = LoggerFactory.getLogger(MenuService.class);

    private final BusinessMenuRepository businessMenuRepository;
    private final BusinessMenuBranchRepository businessMenuBranchRepository;
    private final BusinessBranchesRepository businessBranchesRepository;
    private final RestTemplate restTemplate;

    @Value("${file-service.url:http://file-service:8087}")
    private String fileServiceUrl;

    public MenuService(BusinessMenuRepository businessMenuRepository,
                       BusinessMenuBranchRepository businessMenuBranchRepository,
                       BusinessBranchesRepository businessBranchesRepository,
                       RestTemplate restTemplate,
                       ObjectMapper objectMapper) {
        this.businessMenuRepository = businessMenuRepository;
        this.businessMenuBranchRepository = businessMenuBranchRepository;
        this.businessBranchesRepository = businessBranchesRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Long create(MenuCreateRequest request, MultipartFile image) {
        BusinessBranches branch = businessBranchesRepository.findById(request.getBranchId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sucursal no encontrada"));

        Business business = branch.getBusiness();
        if (business == null || !Objects.equals(business.getId(), request.getBusinessId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La sucursal no pertenece al negocio indicado");
        }

        String folder = business.getGuid() != null ? business.getGuid().toString() : String.valueOf(business.getId());
        String publicUrl;
        if (image == null || image.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe adjuntar la imagen del platillo");
        } else {
            String fileId = uploadToFileService(image, folder);
            publicUrl = fileServiceUrl + "/media/" + fileId + "?folder=" + folder;
        }

        BusinessMenu menu = new BusinessMenu();
        menu.setBusiness(business);
        menu.setNombrePlatillo(request.getNombrePlatillo());
        menu.setImagenPlatillo(publicUrl);
        menu.setPrecio(request.getPrecio());
        menu.setCategoriaMenuId(request.getCategoriaMenuId());
        menu.setDescripcion(request.getDescripcion());
        menu.setTiempoPreparacionMin(request.getTiempoPreparacionMin());
        menu.setCantidadPersonas(request.getCantidadPersonas());
        menu.setCantidadCalorias(request.getCantidadCalorias());
        menu.setIngredientes(request.getIngredientes());
        menu.setDiasDisponibles(request.getDiasDisponibles());

        BusinessMenu saved = businessMenuRepository.save(menu);

        BusinessMenuBranch link = new BusinessMenuBranch();
        link.setBranch(branch);
        link.setMenu(saved);
        businessMenuBranchRepository.save(link);

        return saved.getId();
    }

    @Transactional(readOnly = true)
    public List<MenuDto> listByBranch(Long branchId) {
        List<BusinessMenuBranch> links = businessMenuBranchRepository.findByBranchId(branchId);
        return links.stream()
                .map(BusinessMenuBranch::getMenu)
                .filter(Objects::nonNull)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private MenuDto toDto(BusinessMenu m) {
        MenuDto dto = new MenuDto();
        dto.setId(m.getId());
        dto.setBusinessId(m.getBusiness() != null ? m.getBusiness().getId() : null);
        dto.setNombrePlatillo(m.getNombrePlatillo());
        dto.setImagenPlatillo(m.getImagenPlatillo());
        dto.setPrecio(m.getPrecio());
        dto.setCategoriaMenuId(m.getCategoriaMenuId());
        dto.setDescripcion(m.getDescripcion());
        dto.setTiempoPreparacionMin(m.getTiempoPreparacionMin());
        dto.setCantidadPersonas(m.getCantidadPersonas());
        dto.setCantidadCalorias(m.getCantidadCalorias());
        dto.setIngredientes(m.getIngredientes());
        dto.setDiasDisponibles(m.getDiasDisponibles());
        dto.setStatus(m.getStatus());
        dto.setGuid(m.getGuid());
        dto.setCreatedAt(m.getCreatedAt());
        return dto;
    }

    private String uploadToFileService(MultipartFile file, String folder) {
        try {
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

            InputStreamResource fileResource = new InputStreamResource(file.getInputStream()) {
                @Override
                public String getFilename() {
                    String name = file.getOriginalFilename();
                    return (name != null && !name.isBlank()) ? name : "file";
                }

                @Override
                public long contentLength() throws IOException {
                    return file.getSize();
                }
            };

            HttpHeaders partHeaders = new HttpHeaders();
            String ct = file.getContentType();
            MediaType mediaType = (ct != null && !ct.isBlank())
                    ? MediaType.parseMediaType(ct)
                    : MediaType.APPLICATION_OCTET_STREAM;
            partHeaders.setContentType(mediaType);

            String filename = file.getOriginalFilename();
            if (filename == null || filename.isBlank()) {
                filename = "file";
            }
            partHeaders.setContentDisposition(ContentDisposition
                    .formData()
                    .name("file")
                    .filename(filename)
                    .build());

            HttpEntity<Resource> filePart = new HttpEntity<>(fileResource, partHeaders);
            body.add("file", filePart);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            org.springframework.core.ParameterizedTypeReference<Map<String, String>> responseType =
                    new org.springframework.core.ParameterizedTypeReference<>() {};

            String url = fileServiceUrl + "/media/upload?folder=" + folder;
            int attempts = 0;
            int maxAttempts = 3;
            long backoffMs = 1000L;

            while (true) {
                attempts++;
                try {
                    ResponseEntity<Map<String, String>> response = restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            requestEntity,
                            responseType
                    );

                    Map<String, String> resp = response.getBody();
                    if (resp == null || !resp.containsKey("id")) {
                        throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo al file-service");
                    }
                    return resp.get("id");
                } catch (ResourceAccessException rae) {
                    log.warn("Attempt {}/{} to call file-service failed: {}", attempts, maxAttempts, rae.getMessage());
                    if (attempts >= maxAttempts) {
                        throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error comunicando con file-service: " + rae.getMessage());
                    }
                    try {
                        Thread.sleep(backoffMs * attempts);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }

        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo: " + ex.getMessage());
        }
    }
}
