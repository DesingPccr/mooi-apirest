package com.mooi.service.catalog.mapper.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PermissionMapper {
    public PermissionDto toPrivateDto(Permission permission) {
        PermissionDto dto = new PermissionDto();
        dto.setId(permission.getId());
        dto.setName(permission.getName());
        dto.setDescription(permission.getDescription());
        dto.setCode(permission.getCode());
//        dto.setMenuId(permission.getMenu().getId());
//        dto.setMenuName(permission.getMenu().getName());
//        dto.setResource(permission.getResource());
//        dto.setAction(permission.getAction());
        dto.setStatus(permission.getStatus());
        dto.setGuid(permission.getGuid());
        return dto;
    }

    public List<PermissionDto> toPrivateDtoList(List<Permission> permissions) {
        return permissions.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Permission toEntity(PermissionDto dto) {
        Permission entity = new Permission();
        entity.setName(dto.getName());
//        entity.setResource(dto.getResource());
//        entity.setAction(dto.getAction());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return entity;
    }

    public void updateEntityFromDto(PermissionDto dto, Permission entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
//        if (dto.getResource() != null) entity.setResource(dto.getResource());
//        if (dto.getAction() != null) entity.setAction(dto.getAction());
        if(dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }

    public void deleteEntity(PermissionDto dto) {
        dto.setStatus(StatusConstants.DELETED);
    }
}
