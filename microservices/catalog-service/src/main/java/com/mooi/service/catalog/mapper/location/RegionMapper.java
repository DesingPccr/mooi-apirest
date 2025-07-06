package com.mooi.service.catalog.mapper.location;

import com.mooi.service.catalog.dto.location.RegionDto;
import com.mooi.service.catalog.dto.location.RegionPublicDto;
import com.mooi.service.catalog.model.location.Region;
import com.mooi.shared.enums.StatusEnum;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RegionMapper {
//    public RegionDto toDto(Region region) {
//        RegionDto dto = new RegionDto();
//        dto.setId(region.getId());
//        dto.setCountryId(dto.getCountryId());
//        dto.setName(region.getName());
//        dto.setCode(region.getCode());
//        return dto;
//    }

    public RegionPublicDto toPublicDto(Region region) {
        RegionPublicDto dto = new RegionPublicDto();
        dto.setId(region.getId());
        dto.setName(region.getName());
        dto.setZipCode(region.getZipCode());
        return dto;
    }

    public List<RegionPublicDto> toPublicDtoList(List<Region> regions) {
        return regions.stream().map(this::toPublicDto).collect(Collectors.toList());
    }

    public RegionDto toPrivateDto(Region region) {
        RegionDto dto = new RegionDto();
        dto.setId(region.getId());
        dto.setCountryId(dto.getCountryId());
        dto.setName(region.getName());
        dto.setCode(region.getCode());
        dto.setZipCode(region.getZipCode());
        dto.setStatus(region.getStatus());
        return dto;
    }

    public List<RegionDto> toPrivateDtoList(List<Region> regions) {
        return regions.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Region toEntity(RegionDto dto) {
        Region entity = new Region();
        entity.setCountryId(dto.getCountryId());
        entity.setName(dto.getName());
        entity.setCode(dto.getCode());
        entity.setZipCode(dto.getZipCode());
        return entity;
    }

    public void updateEntityFromDto(RegionDto dto, Region entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getCode() != null) entity.setCode(dto.getCode());
        if (dto.getZipCode() != null) entity.setZipCode(dto.getZipCode());
    }

    public void deleteEntity(RegionDto dto) {
        dto.setStatus(StatusEnum.DELETED);
    }
}
