package com.mooi.service.catalog.mapper.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDto;
import com.mooi.service.catalog.model.catalog.Maestro;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MaestroMapper {
    public MaestroDto toPrivateDto(Maestro maestro) {
        MaestroDto dto = new MaestroDto();
        dto.setId(maestro.getId());
        dto.setName(maestro.getName());
        dto.setIsProfile(maestro.getIsProfile());
        dto.setStatus(maestro.getStatus());
        dto.setGuid(maestro.getGuid());
        return dto;
    }

    public List<MaestroDto> toPrivateDtoList(List<Maestro> maestros) {
        return maestros.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Maestro toEntity(MaestroDto dto) {
        Maestro maestro = new Maestro();
        maestro.setName(dto.getName());
        maestro.setIsProfile(dto.getIsProfile());
        maestro.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return maestro;
    }

    public void updateEntityFromDto(MaestroDto dto, Maestro entity) {
       if(dto.getName() != null)  entity.setName(dto.getName());
       if(dto.getIsProfile() != null)  entity.setIsProfile(dto.getIsProfile());
       if(dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }
}
