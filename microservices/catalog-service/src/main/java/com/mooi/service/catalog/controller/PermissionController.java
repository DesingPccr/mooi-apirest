package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.service.auth.PermissionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<PermissionDto> getPrivate() {
        return permissionService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public PermissionDto create(@RequestBody PermissionDto dto) {
        return permissionService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public PermissionDto update(@PathVariable Long id, @RequestBody PermissionDto dto) {
        return permissionService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        permissionService.delete(id);
    }
}
