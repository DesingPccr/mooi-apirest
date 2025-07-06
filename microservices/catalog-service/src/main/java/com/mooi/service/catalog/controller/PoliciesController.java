package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.auth.PoliciesDto;
import com.mooi.service.catalog.service.auth.PoliciesService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policies")
public class PoliciesController {

    private final PoliciesService policiesService;

    public PoliciesController(PoliciesService policiesService) {
        this.policiesService = policiesService;
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<PoliciesDto> getPrivate() {
        return policiesService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public PoliciesDto create(@RequestBody PoliciesDto dto) {
        return policiesService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public PoliciesDto update(@PathVariable Long id, @RequestBody PoliciesDto dto) {
        return policiesService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        policiesService.delete(id);
    }
}
