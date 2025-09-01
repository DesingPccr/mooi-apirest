package com.mooi.service.catalog.service.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDetalleDto;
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

    public List<MaestroDetalleDto> getPrivate(UUID guidMaestro) {
        var maestro = maestroRepository.findByGuid(guidMaestro);
        if(maestro == null) {
            throw  new EntityNotFoundException("Maestro not found with guid: " + guidMaestro);
        }

        return maestroDetalleMapper.toPrivateDtoList(maestroDetalleRepository.findAllByGuidParent(maestro.getGuid()));
    }

    public MaestroDetalleDto create(MaestroDetalleDto dto) {
        MaestroDetalle entity = maestroDetalleMapper.toEntity(dto);
        MaestroDetalle saved = maestroDetalleRepository.save(entity);
        return maestroDetalleMapper.toPrivateDto(saved);
    }

    public void update(UUID guid, MaestroDetalleDto dto) {
        var maestroDetalle = maestroDetalleRepository.findByGuid(guid);
        if (maestroDetalle == null) {
            throw new EntityNotFoundException("MaestroDetalle not found with guid: " + guid);
        }
        maestroDetalleMapper.updateEntityFromDto(dto, maestroDetalle);
        maestroDetalleRepository.save(maestroDetalle);
    }

    public List<MaestroDetalleDto> getPublicByCategoryName(String name) {
        var maestro = maestroRepository.findByName(name);
        if (maestro == null) {
            throw new EntityNotFoundException("Maestro not found with name: " + name);
        }
        var detalles = maestroDetalleRepository.findAllByGuidParent(maestro.getGuid());
        return maestroDetalleMapper.toPrivateDtoList(detalles);
    }

    public List<MaestroDetalleDto> getPublicByParentId(UUID parentGuid) {
        var detalles = maestroDetalleRepository.findAllByGuidParent(parentGuid);
        return maestroDetalleMapper.toPrivateDtoList(detalles);
    }
}

