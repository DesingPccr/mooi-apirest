package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.location.RegionDto;
import com.mooi.service.catalog.dto.location.RegionPublicDto;
import com.mooi.service.catalog.model.location.Region;
import com.mooi.service.catalog.service.location.RegionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/region")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) { this.regionService = regionService; }

    @GetMapping("/public/{countryId}")
    public List<Region> getPublic(@PathVariable Long countryId) {
        return regionService.getPublic(countryId);
    }

    @GetMapping("/public/name/{name}")
    public RegionPublicDto getPublicName(@PathVariable String name) {
        return regionService.getPublicByName(name);
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private/{countryId}")
    @PreAuthorize("hasRole('developer')")
    public List<Region> getPrivate(@PathVariable Long countryId) {
        return regionService.getPrivate(countryId);
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public RegionDto create(@RequestBody RegionDto dto) {
        return regionService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public RegionDto update(@PathVariable Long id, @RequestBody RegionDto dto) {
        return regionService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        regionService.delete(id);
    }
}
