package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.dto.auth.RolePermissionWithMenuIdDto;
import com.mooi.service.catalog.service.auth.RolesService;
import org.apache.logging.log4j.Logger;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RolesController {
    private final Logger logger = org.apache.logging.log4j.LogManager.getLogger(RolesController.class);

    private final RolesService rolesService;


    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping("/public")
    public List<RoleDto> getPublic() {
        return rolesService.getPublicRoles();
    }

    @GetMapping("/public/{name}")
    public RoleDto getPublicByName(@PathVariable String name) {
        return rolesService.getPublicRoleByName(name);
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<RoleDto> getPrivate() {
        logger.info("GET /roles/private");
        return rolesService.getPrivate();
    }

    @GetMapping("/private/permission-with-menu")
    @PreAuthorize("hasRole('developer')")
    public List<RolePermissionWithMenuIdDto> getRolesPermissionWithMenuPrivate() {
        return rolesService.getRolesPermissionWithMenuPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public RoleDto create(@RequestBody RoleDto dto) {
        return rolesService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public RoleDto update(@PathVariable Long id, @RequestBody RoleDto dto) {
        return rolesService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        rolesService.delete(id);
    }

//    @PostMapping("/private/{id}/permissions")
//    public void assignPermissions(@RequestBody AssignPermissionsDto dto) { rolesService.assignPermissions(dto.getTableId(), dto.getPermissionIds()); }
//
//    @DeleteMapping("/private/{roleId}/permissions/{permissionId}")
//    @PreAuthorize("hasRole('developer')")
//    public void removePermission(@PathVariable Long roleId,
//                                 @PathVariable Long permissionId) { rolesService.removePermission(roleId, permissionId); }
}
