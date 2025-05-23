package com.mooi.service.catalog.controller;


import com.mooi.service.catalog.dto.PaisAdminDto;
import com.mooi.service.catalog.dto.PaisMobileDto;
import com.mooi.service.catalog.service.PaisService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paises")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    // Endpoint para mobile (retorna solo información básica)
//    @GetMapping("/mobile")
    @GetMapping({"/public"})
    public List<PaisMobileDto> getCountriesForMobile() {
        return paisService.getBasicCountryList();
    }

    // Endpoint para web (requiere auth, devuelve detalles completos)
    @GetMapping("/admin")
    @PreAuthorize("hasRole('developer')")
    public List<PaisAdminDto> getCountriesForAdmin() {
        return paisService.getFullCountryList();
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @PostMapping
    @PreAuthorize("hasRole('developer')")
    public PaisAdminDto createCountry(@RequestBody PaisAdminDto dto) {
        return paisService.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('developer')")
    public PaisAdminDto updateCountry(@PathVariable Long id, @RequestBody PaisAdminDto dto) {
        return paisService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('developer')")
    public void deleteCountry(@PathVariable Long id) {
        paisService.delete(id);
    }



}
