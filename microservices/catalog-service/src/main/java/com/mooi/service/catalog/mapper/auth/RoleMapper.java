package com.mooi.service.catalog.mapper.auth;

import com.mooi.service.catalog.dto.auth.PermissionWithMenuIdDto;
import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.dto.auth.RolePermissionWithMenuIdDto;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.shared.constants.StatusConstants;
import com.mooi.shared.enums.StatusEnum;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RoleMapper {
    public RoleDto toPublicDto(Role role) {
        RoleDto dto = new RoleDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDescription(role.getDescription());
        return dto;
    }

    public List<RoleDto> toPublicDtoList(List<Role> role) {
        return role.stream().map(this::toPublicDto).collect(Collectors.toList());
    }

    public RoleDto toPrivateDto(Role role) {
        RoleDto dto = new RoleDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDescription(role.getDescription());
        dto.setStatus(role.getStatus());
        dto.setCreatedAt(role.getCreatedAt());
        dto.setGuid(role.getGuid());
        dto.setPermissions(role.getPermissions());
        return dto;
    }

    public List<RoleDto> toPrivateDtoList(List<Role> role) {
        return role.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public RolePermissionWithMenuIdDto toRolePermissionWithMenuIdPrivateDto(Role role) {
        RolePermissionWithMenuIdDto dto = new RolePermissionWithMenuIdDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDescription(role.getDescription());
        dto.setStatus(role.getStatus());
        dto.setCreatedAt(role.getCreatedAt());
        dto.setGuid(role.getGuid());

        Set<PermissionWithMenuIdDto> permissionDtos = new HashSet<>();

        for (Permission permission : role.getPermissions()) {
            if (permission.getMenus() != null) {
                for (Menu menu : permission.getMenus()) {
                    PermissionWithMenuIdDto permDto = new PermissionWithMenuIdDto(
                            permission.getId(),
                            permission.getName(),
                            permission.getGuid(),
                            menu.getId(),
                            menu.getName()
                    );
                    permissionDtos.add(permDto);
                }
            }
        }

        dto.setPermissions(permissionDtos);
        return dto;
    }

    public List<RolePermissionWithMenuIdDto> toRolePermissionWithMenuIdPrivateDtoList(List<Role> role) {
        return role.stream().map(this::toRolePermissionWithMenuIdPrivateDto).collect(Collectors.toList());
    }

    public Role toEntity(RoleDto dto) {
        Role role = new Role();
        role.setName(dto.getName());
        role.setDescription(dto.getDescription());
        role.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return role;
    }

    public void updateEntityFromDto(RoleDto dto, Role entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if(dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }

    public void deleteEntity(RoleDto dto) {
        dto.setStatus(StatusConstants.DELETED);
    }
}
