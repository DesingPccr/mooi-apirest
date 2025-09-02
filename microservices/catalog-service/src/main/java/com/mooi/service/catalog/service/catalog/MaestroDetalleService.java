package com.mooi.service.catalog.service.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDetalleDto;
import com.mooi.service.catalog.dto.catalog.MaestroDetalleCreateRequest;
import com.mooi.service.catalog.mapper.catalog.MaestroDetalleMapper;
import com.mooi.service.catalog.model.catalog.MaestroDetalle;
import com.mooi.service.catalog.repository.catalog.MaestroDetalleRepository;
import com.mooi.service.catalog.repository.catalog.MaestroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MaestroDetalleService {
    private final MaestroDetalleRepository maestroDetalleRepository;
    private final MaestroRepository maestroRepository;
    private final MaestroDetalleMapper maestroDetalleMapper;

    public MaestroDetalleService(MaestroDetalleRepository maestroDetalleRepository, MaestroRepository maestroRepository, MaestroDetalleMapper maestroDetalleMapper) {
        this.maestroDetalleRepository = maestroDetalleRepository;
        this.maestroRepository = maestroRepository;
        this.maestroDetalleMapper = maestroDetalleMapper;
    }

    public List<MaestroDetalleDto> getPrivate(UUID maestroGuid) {
        var maestro = maestroRepository.findByGuid(maestroGuid);
        if(maestro == null) {
            throw  new EntityNotFoundException("Maestro not found with guid: " + maestroGuid);
        }

        return maestroDetalleMapper.toPrivateDtoList(maestroDetalleRepository.findAllByMaestroId(maestro.getId()));
    }

    // public MaestroDetalleDto create(MaestroDetalleDto dto) {
    //     MaestroDetalle entity = maestroDetalleMapper.toEntity(dto);
    //     MaestroDetalle saved = maestroDetalleRepository.save(entity);
    //     return maestroDetalleMapper.toPrivateDto(saved);
    // }

    public MaestroDetalleDto create(MaestroDetalleCreateRequest req) {
        var maestro = maestroRepository.findByGuid(req.getMaestroId());
        if (maestro == null) {
            throw new EntityNotFoundException("Maestro not found with guid: " + req.getMaestroId());
        }
        MaestroDetalle entity = new MaestroDetalle();
        entity.setMaestroId(maestro.getId());
        entity.setName(req.getName());
        entity.setDescription(req.getDescription());
        entity.setStatus(req.getStatus());
        Long normalizedParentId = (req.getParentId() != null && req.getParentId() == 0L) ? null : req.getParentId();
        entity.setParentId(normalizedParentId);
        MaestroDetalle saved = maestroDetalleRepository.save(entity);
        return maestroDetalleMapper.toPrivateDto(saved);
    }

    public MaestroDetalleDto update(UUID guid, MaestroDetalleDto dto) {
        var maestroDetalle = maestroDetalleRepository.findByGuid(guid);
        if (maestroDetalle == null) {
            throw new EntityNotFoundException("MaestroDetalle not found with guid: " + guid);
        }
        maestroDetalleMapper.updateEntityFromDto(dto, maestroDetalle);
        MaestroDetalle saved = maestroDetalleRepository.save(maestroDetalle);
        return maestroDetalleMapper.toPrivateDto(saved);
    }

    public List<MaestroDetalleDto> getPublicByCategoryName(String name) {
        var maestro = maestroRepository.findByName(name);
        if (maestro == null) {
            throw new EntityNotFoundException("Maestro not found with name: " + name);
        }
        var detalles = maestroDetalleRepository.findPublicAllByMaestroId(maestro.getId());
        return maestroDetalleMapper.toPrivateDtoList(detalles);
    }

    public List<MaestroDetalleDto> getPublicByParentId(UUID parentGuid) {
        var parent = maestroDetalleRepository.findByGuid(parentGuid);
        if (parent == null) {
            throw new EntityNotFoundException("MaestroDetalle not found with guid: " + parentGuid);
        }
        var detalles = maestroDetalleRepository.findAllByParentId(parent.getId());
        return maestroDetalleMapper.toPrivateDtoList(detalles);
    }
}

