package com.mooi.service.catalog.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
public class AssignPermissionsDto {
    private Long tableId;
    private Set<Long> permissionIds;

    AssignPermissionsDto(){}
}
