package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.service.ui.MenuService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<MenuDto> getPrivate() {
        return menuService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public MenuDto create(@RequestBody MenuDto dto) {
        return menuService.create(dto);
    }

    @PutMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public MenuDto update(@PathVariable Long id, @RequestBody MenuDto dto) {
        return menuService.update(id, dto);
    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        menuService.delete(id);
    }
}