package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.auth.RoleMenuPermissionAssignRequest;
import com.mooi.service.catalog.dto.auth.RoleMenuPermissionDto;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.service.auth.RoleMenuPermissionService;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/role-menu-permissions")
public class RoleMenuPermissionController {
    private final Logger logger = org.apache.logging.log4j.LogManager.getLogger(RoleMenuPermissionController.class);

    private final RoleMenuPermissionService roleMenuPermissionService;

    public RoleMenuPermissionController(RoleMenuPermissionService roleMenuPermissionService) {
        this.roleMenuPermissionService = roleMenuPermissionService;
    }

    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<RoleMenuPermissionDto> getRoleMenuPermissions(@RequestParam UUID roleGuid) {
        return roleMenuPermissionService.getRoleMenuPermissions(roleGuid);
    }

    @PostMapping("/assign")
    public ResponseEntity<Void> assignRoleMenuPermissions(@RequestBody RoleMenuPermissionAssignRequest request) {
        roleMenuPermissionService.assignPermissions(request);
        return ResponseEntity.ok().build();
    }

}
