package com.mooi.service.catalog.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RoleMenuPermissionDto {
    private Long menuId;
    private Long permissionId;
    private Long roleId;

    public RoleMenuPermissionDto() {}

    public RoleMenuPermissionDto(Long menuId, Long permissionId) {
        this.menuId = menuId;
        this.permissionId = permissionId;
    }
}
