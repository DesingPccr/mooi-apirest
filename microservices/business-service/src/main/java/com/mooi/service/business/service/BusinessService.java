package com.mooi.service.business.service;

import com.mooi.service.business.dto.business.BusinessBranchesRequest;
import com.mooi.service.business.dto.business.BusinessBranchesDto;
import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.dto.business.BusinessRequest;
import com.mooi.service.business.mapper.negocio.BusinessMapper;
import com.mooi.service.business.model.business.Business;
import com.mooi.service.business.model.business.BusinessBranches;
import com.mooi.service.business.model.business.BusinessPreferencia;
import com.mooi.service.business.repository.negocio.BusinessBranchesRepository;
import com.mooi.service.business.repository.negocio.BusinessPreferenciaRepository;
import com.mooi.service.business.repository.negocio.BusinessRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BusinessService {

    private final BusinessRepository businessRepository;
    private final BusinessMapper businessMapper;
    private final BusinessPreferenciaRepository businessPreferenciaRepository;
    private final BusinessBranchesRepository businessBranchesRepository;

    public BusinessService(
            BusinessRepository businessRepository,
            BusinessMapper businessMapper,
            BusinessPreferenciaRepository businessPreferenciaRepository,
            BusinessBranchesRepository businessBranchesRepository
    ) {
        this.businessRepository = businessRepository;
        this.businessMapper = businessMapper;
        this.businessPreferenciaRepository = businessPreferenciaRepository;
        this.businessBranchesRepository = businessBranchesRepository;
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
    public BusinessDto create(BusinessRequest request) {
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
            branch.setName(br.getName());
            branch.setAddress(br.getAddress());
            branch.setPhone(br.getPhone());
            branch.setCountryId(br.getCountryId());
            branch.setRegionId(br.getRegionId());
            branch.setLatitude(br.getLatitude());
            branch.setLongitude(br.getLongitude());
            branch.setOpeningTime(br.getOpeningTime());
            branch.setClosingTime(br.getClosingTime());
            businessBranchesRepository.save(branch);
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
        branch.setOpeningTime(request.getOpeningTime());
        branch.setClosingTime(request.getClosingTime());

        BusinessBranches saved = businessBranchesRepository.save(branch);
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
}
