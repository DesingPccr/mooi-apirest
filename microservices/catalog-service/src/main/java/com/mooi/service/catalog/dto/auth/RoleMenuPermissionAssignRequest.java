package com.mooi.service.catalog.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class RoleMenuPermissionAssignRequest {
    private UUID roleGuid;
    private List<AssignPermissionsDto> assignments;

    public RoleMenuPermissionAssignRequest(){}

}