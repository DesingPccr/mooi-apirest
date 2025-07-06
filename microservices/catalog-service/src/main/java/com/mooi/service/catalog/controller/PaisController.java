package com.mooi.service.catalog.controller;


import com.mooi.service.catalog.dto.PaisPrivateDto;
import com.mooi.service.catalog.dto.PaisPublicDto;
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
    @GetMapping("/public")
    public List<PaisPublicDto> getCountriesPublic() {
        return paisService.getPublicCountryList();
    }

    @GetMapping("/public/{name}")
    public PaisPublicDto getCountriesPublicByName(@PathVariable String name) {
        return paisService.getPublicCountryByName(name);
    }

    // Endpoint para web (requiere auth, devuelve detalles completos)
    @GetMapping("/admin")
    @PreAuthorize("hasRole('developer')")
    public List<PaisPrivateDto> getCountriesPrivate() {
        return paisService.getPrivateCountryList();
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @PostMapping
    @PreAuthorize("hasRole('developer')")
    public PaisPrivateDto createCountry(@RequestBody PaisPrivateDto dto) {
        return paisService.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('developer')")
    public PaisPrivateDto updateCountry(@PathVariable Long id, @RequestBody PaisPrivateDto dto) {
        return paisService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('developer')")
    public void deleteCountry(@PathVariable Long id) {
        paisService.delete(id);
    }
}
