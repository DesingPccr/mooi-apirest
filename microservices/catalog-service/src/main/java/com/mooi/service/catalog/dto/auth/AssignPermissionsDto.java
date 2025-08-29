package com.mooi.service.catalog.dto.auth;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AssignPermissionsDto {
    private Long menuId;
    private Long permissionId;
}