package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.service.location.CountryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {
    
    private final CountryService countryService;
    
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/public")
    public List<CountryDto> getPublic() {
        return countryService.getPublic();
    }

    @GetMapping("/public/{name}")
    public CountryDto getPublicByName(@PathVariable String name) {
        return countryService.getPublicByName(name);
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<CountryDto> getPrivate() {
        return countryService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public CountryDto create(@RequestBody CountryDto dto) {
        return countryService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public CountryDto update(@PathVariable Long id, @RequestBody CountryDto dto) {
        return countryService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        countryService.delete(id);
    }
}
