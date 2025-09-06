package com.mooi.service.business.service;

import com.mooi.service.business.dto.business.BusinessBranchesRequest;
import com.mooi.service.business.dto.business.BusinessBranchesDto;
import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.dto.business.BusinessRequest;
import com.mooi.service.business.mapper.negocio.BusinessMapper;
import com.mooi.service.business.model.business.Business;
import com.mooi.service.business.model.business.BusinessBranches;
import com.mooi.service.business.model.business.BusinessPreferencia;
import com.mooi.service.business.model.business.BusinessBranchDays;
import com.mooi.service.business.repository.negocio.BusinessBranchesRepository;
import com.mooi.service.business.repository.negocio.BusinessPreferenciaRepository;
import com.mooi.service.business.repository.negocio.BusinessRepository;

import java.io.IOException;

import com.mooi.service.business.repository.negocio.BusinessBranchDaysRepository;
// import com.mooi.service.business.repository.negocio.BusinessImagesRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ContentDisposition;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
// import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;


import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BusinessService {

    private static final Logger log = LoggerFactory.getLogger(BusinessService.class);

    private final BusinessRepository businessRepository;
    private final BusinessMapper businessMapper;
    private final BusinessPreferenciaRepository businessPreferenciaRepository;
    private final BusinessBranchesRepository businessBranchesRepository;
    private final BusinessBranchDaysRepository businessBranchDaysRepository;
    // private final BusinessImagesRepository businessImagesRepository;
    private final RestTemplate restTemplate;

    
    //@Value("${file-service.url}")
    @Value("${file-service.url:http://file-service:8087}")
    private String fileServiceUrl;

    public BusinessService(
            BusinessRepository businessRepository,
            BusinessMapper businessMapper,
            BusinessPreferenciaRepository businessPreferenciaRepository,
            BusinessBranchesRepository businessBranchesRepository,
            BusinessBranchDaysRepository businessBranchDaysRepository,
            RestTemplate restTemplate
    ) {
        this.businessRepository = businessRepository;
        this.businessMapper = businessMapper;
        this.businessPreferenciaRepository = businessPreferenciaRepository;
        this.businessBranchesRepository = businessBranchesRepository;
        this.businessBranchDaysRepository = businessBranchDaysRepository;
        this.restTemplate = restTemplate;
    }

    public List<BusinessDto> listByOwnerId(Long ownerId) {
        List<Business> businesses = businessRepository.findByOwnerId(ownerId);
        List<BusinessDto> dtos = businessMapper.toDtoList(businesses);
        // Enriquecer con la cantidad de sucursales
        for (BusinessDto dto : dtos) {
            long count = businessBranchesRepository.countByBusinessId(dto.getId());
            dto.setBranchesCount(count);
        }
        return dtos;
    }

    @Transactional
    public BusinessDto create(BusinessRequest request, List<MultipartFile> images, List<String> imageLocations) {
        Business entity = businessMapper.toEntity(request);
        Business saved = businessRepository.save(entity);

        // Persistir preferencias si vienen en el request
        if (request.getPreferencias() != null && !request.getPreferencias().isEmpty()) {
            List<BusinessPreferencia> preferencias = request.getPreferencias().stream()
                .filter(Objects::nonNull)
                .map(p -> {
                    BusinessPreferencia bp = new BusinessPreferencia();
                    bp.setBusiness(saved);
                    bp.setPreferenciaId(p.getPreferenciaId());
                    bp.setRespuesta(p.getRespuesta());
                    // status se deja a null para que la BD aplique default 'ACTIVE'
                    return bp;
                })
                .collect(Collectors.toList());
            businessPreferenciaRepository.saveAll(preferencias);
        }

        // Persistir sucursal si viene en el request
        if (request.getBranch() != null) {
            BusinessBranchesRequest br = request.getBranch();
            BusinessBranches branch = new BusinessBranches();
            branch.setBusiness(saved);
            branch.setName("Sede principal");
            branch.setAddress(br.getAddress());
            branch.setPhone(br.getPhone());
            branch.setCountryId(br.getCountryId());
            branch.setRegionId(br.getRegionId());
            branch.setLatitude(br.getLatitude());
            branch.setLongitude(br.getLongitude());
            branch.setOpeningTime(parseAmPmToLocalTime(br.getOpeningTime()));
            branch.setClosingTime(parseAmPmToLocalTime(br.getClosingTime()));
            BusinessBranches savedBranch = businessBranchesRepository.save(branch);

            // Guardar días de atención
            if (br.getDiasDeSemana() != null && !br.getDiasDeSemana().isEmpty()) {
                List<BusinessBranchDays> days = br.getDiasDeSemana().stream()
                        .filter(Objects::nonNull)
                        .map(d -> {
                            BusinessBranchDays bbd = new BusinessBranchDays();
                            bbd.setBranch(savedBranch);
                            bbd.setDayId(d.getId());
                            return bbd;
                        })
                        .collect(Collectors.toList());
                businessBranchDaysRepository.saveAll(days);
            }
        }

        // Subir imágenes y registrar en file-service (media.config_files)
        if (images != null && !images.isEmpty()) {
            String folder = saved.getGuid() != null ? saved.getGuid().toString() : String.valueOf(saved.getId());
            for (int i = 0; i < images.size(); i++) {
                MultipartFile file = images.get(i);
                if (file == null || file.isEmpty()) continue;
                Integer typeFileId = 1; // valor por defecto
                if (imageLocations != null && i < imageLocations.size()) {
                    try {
                        typeFileId = Integer.valueOf(imageLocations.get(i));
                    } catch (NumberFormatException ignore) {
                        // si no es numérico, se usa 1 por defecto
                    }
                }
                // Sube el archivo y registra en file-service con DTO 'data'
                uploadToFileService(file, folder, saved.getId(), typeFileId);
            }
        }

        return businessMapper.toDto(saved);
    }

    @Transactional
    public Long createBranch(Long ownerId, Long businessId, BusinessBranchesRequest request) {
        // Validar que el negocio exista y pertenezca al owner
        Business business = businessRepository.findById(businessId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Negocio no encontrado"));
        if (!Objects.equals(business.getOwnerId(), ownerId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado para modificar este negocio");
        }

        BusinessBranches branch = new BusinessBranches();
        branch.setBusiness(business);
        branch.setName(request.getName());
        branch.setAddress(request.getAddress());
        branch.setPhone(request.getPhone());
        branch.setCountryId(request.getCountryId());
        branch.setRegionId(request.getRegionId());
        branch.setLatitude(request.getLatitude());
        branch.setLongitude(request.getLongitude());
        branch.setOpeningTime(parseAmPmToLocalTime(request.getOpeningTime()));
        branch.setClosingTime(parseAmPmToLocalTime(request.getClosingTime()));

        BusinessBranches saved = businessBranchesRepository.save(branch);

        // Guardar días de atención
        if (request.getDiasDeSemana() != null && !request.getDiasDeSemana().isEmpty()) {
            List<BusinessBranchDays> days = request.getDiasDeSemana().stream()
                    .filter(Objects::nonNull)
                    .map(d -> {
                        BusinessBranchDays bbd = new BusinessBranchDays();
                        bbd.setBranch(saved);
                        bbd.setDayId(d.getId());
                        return bbd;
                    })
                    .collect(Collectors.toList());
            businessBranchDaysRepository.saveAll(days);
        }
        return saved.getId();
    }

    @Transactional(readOnly = true)
    public List<BusinessBranchesDto> listBranchesByBusinessGuid(Long ownerId, UUID businessGuid) {
        Business business = businessRepository.findByGuid(businessGuid)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Negocio no encontrado"));
        if (!Objects.equals(business.getOwnerId(), ownerId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado para ver este recurso");
        }

        List<BusinessBranches> branches = businessBranchesRepository.findByBusinessId(business.getId());
        return branches.stream().map(b -> {
            BusinessBranchesDto dto = new BusinessBranchesDto();
            dto.setId(b.getId());
            dto.setBusinessId(business.getId());
            dto.setName(b.getName());
            dto.setAddress(b.getAddress());
            dto.setPhone(b.getPhone());
            dto.setCountryId(b.getCountryId());
            dto.setRegionId(b.getRegionId());
            dto.setLatitude(b.getLatitude());
            dto.setLongitude(b.getLongitude());
            dto.setOpeningTime(b.getOpeningTime());
            dto.setClosingTime(b.getClosingTime());
            dto.setStatus(b.getStatus());
            return dto;
        }).collect(Collectors.toList());
    }

    private LocalTime parseAmPmToLocalTime(String value) {
        if (value == null || value.isBlank()) return null;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("h:mm a");
        try {
            return LocalTime.parse(value.trim(), fmt);
        } catch (DateTimeParseException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato de hora inválido. Use hh:mm AM/PM");
        }
    }

    private String uploadToFileService(MultipartFile file, String folder, Long businessId, Integer typeFileId) {
    try {
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

        // Resource que mantiene nombre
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
        // Asegurar un MediaType no nulo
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

        // Parte JSON 'data' para registrar en media.config_files
        HttpHeaders jsonHeaders = new HttpHeaders();
        jsonHeaders.setContentType(MediaType.APPLICATION_JSON);
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (businessId != null) sb.append("\"businessesId\":").append(businessId).append(",");
        // usersId no se envía en este flujo
        if (typeFileId != null) sb.append("\"typeFileId\":").append(typeFileId);
        // imageUrl lo calcula el file-service
        sb.append("}");
        HttpEntity<String> dataPart = new HttpEntity<>(sb.toString(), jsonHeaders);
        body.add("data", dataPart);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        org.springframework.core.ParameterizedTypeReference<Map<String, String>> responseType =
                new org.springframework.core.ParameterizedTypeReference<>() {};

        String url = fileServiceUrl + "/media/upload?folder=" + folder;
        int attempts = 0;
        int maxAttempts = 3;
        long backoffMs = 1000L; // 1s base

        while (true) {
            attempts++;
            try {
                org.springframework.http.ResponseEntity<Map<String, String>> response = restTemplate.exchange(
                        url,
                        org.springframework.http.HttpMethod.POST,
                        requestEntity,
                        responseType
                );

                Map<String, String> resp = response.getBody();
                if (resp == null || !resp.containsKey("id")) {
                    throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo al file-service");
                }
                return resp.get("id");
            } catch (ResourceAccessException rae) {
                // Typical for connection refused / timeouts
                log.warn("Attempt {}/{} to call file-service failed: {}", attempts, maxAttempts, rae.getMessage());
                if (attempts >= maxAttempts) {
                    throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error comunicando con file-service: " + rae.getMessage());
                }
                try {
                    Thread.sleep(backoffMs * attempts); // simple incremental backoff
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

    } catch (Exception ex) {
        throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo: " + ex.getMessage());
    }
}


    // private String uploadToFileService(MultipartFile file, String folder) {
    //     try {
    //         MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
    //         ByteArrayResource fileResource = new ByteArrayResource(file.getBytes()) {
    //             @Override
    //             public String getFilename() {
    //                 return file.getOriginalFilename();
    //             }
    //         };

    //         // Build part with explicit headers
    //         HttpHeaders partHeaders = new HttpHeaders();
    //         String contentType = file.getContentType() != null ? file.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE;
    //         partHeaders.setContentType(MediaType.parseMediaType(contentType));
    //         partHeaders.setContentDisposition(ContentDisposition.formData().name("file").filename(file.getOriginalFilename() != null ? file.getOriginalFilename() : "file").build());
    //         HttpEntity<ByteArrayResource> filePart = new HttpEntity<>(fileResource, partHeaders);
    //         body.add("file", filePart);

    //         HttpHeaders headers = new HttpHeaders();
    //         headers.setContentType(MediaType.MULTIPART_FORM_DATA);
    //         HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

    //         @SuppressWarnings("unchecked")
    //         java.util.Map<String, String> resp = restTemplate.postForObject(
    //                 fileServiceUrl + "/files/upload?folder=" + folder,
    //                 requestEntity,
    //                 java.util.Map.class
    //         );
    //         if (resp == null || !resp.containsKey("id")) {
    //             throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo al file-service");
    //         }
    //         return resp.get("id");
    //     } catch (Exception ex) {
    //         throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error subiendo archivo: " + ex.getMessage());
    //     }
    // }
}

