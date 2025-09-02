package com.mooi.service.catalog.mapper.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDetalleDto;
import com.mooi.service.catalog.model.catalog.MaestroDetalle;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MaestroDetalleMapper {
    public MaestroDetalleDto toPrivateDto(MaestroDetalle maestroDetalle) {
        MaestroDetalleDto dto = new MaestroDetalleDto();
        dto.setId(maestroDetalle.getId());
        dto.setMaestroId(maestroDetalle.getMaestroId());
        dto.setName(maestroDetalle.getName());
        dto.setDescription(maestroDetalle.getDescription());
        dto.setStatus(maestroDetalle.getStatus());
        dto.setGuid(maestroDetalle.getGuid());
        dto.setParentId(maestroDetalle.getParentId());
        dto.setCreatedAt(maestroDetalle.getCreatedAt());
        dto.setUpdatedAt(maestroDetalle.getUpdatedAt());
        return dto;
    }

    public List<MaestroDetalleDto> toPrivateDtoList(List<MaestroDetalle> maestroDetalles) {
        return maestroDetalles.stream().map(this::toPrivateDto).toList();
    }

    public MaestroDetalle toEntity(MaestroDetalleDto dto) {
        MaestroDetalle maestroDetalle = new MaestroDetalle();
        maestroDetalle.setMaestroId(dto.getMaestroId());
        maestroDetalle.setName(dto.getName());
        maestroDetalle.setDescription(dto.getDescription());
        maestroDetalle.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        Long normalizedParentId = (dto.getParentId() != null && dto.getParentId() == 0L) ? null : dto.getParentId();
        maestroDetalle.setParentId(normalizedParentId);
        return maestroDetalle;
    }

    public void updateEntityFromDto(MaestroDetalleDto dto, MaestroDetalle entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        if (dto.getParentId() != null) {
            Long normalizedParentId = (dto.getParentId() != null && dto.getParentId() == 0L) ? null : dto.getParentId();
            entity.setParentId(normalizedParentId);
        }
    }
}

