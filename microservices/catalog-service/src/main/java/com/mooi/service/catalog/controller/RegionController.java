package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.location.RegionDto;
import com.mooi.service.catalog.dto.location.RegionPublicDto;
import com.mooi.service.catalog.model.location.Region;
import com.mooi.service.catalog.service.location.RegionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/region")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) { this.regionService = regionService; }

    @GetMapping("/public/{countryGuid}")
    public List<RegionPublicDto> getPublic(@PathVariable UUID countryGuid) {
        return regionService.getPublic(countryGuid);
    }

    @GetMapping("/public/name/{name}")
    public RegionPublicDto getPublicName(@PathVariable String name) {
        return regionService.getPublicByName(name);
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private/{countryGuid}")
    @PreAuthorize("hasRole('developer')")
    public List<RegionDto> getPrivate(@PathVariable UUID countryGuid) {
        return regionService.getPrivate(countryGuid);
    }

    @PostMapping("/private/{countryGuid}")
    @PreAuthorize("hasRole('developer')")
    public RegionDto create(@PathVariable UUID countryGuid, @RequestBody RegionDto dto) {
        return regionService.create(countryGuid, dto);
    }

    @PutMapping("/private/{countryGuid}")
    @PreAuthorize("hasRole('developer')")
    public RegionDto update(@PathVariable UUID countryGuid, @RequestBody RegionDto dto) {
        return regionService.update(countryGuid, dto);
    }

//    @DeleteMapping("/private/{id}")
//    @PreAuthorize("hasRole('developer')")
//    public void delete(@PathVariable Long id) {
//        regionService.delete(id);
//    }
}
