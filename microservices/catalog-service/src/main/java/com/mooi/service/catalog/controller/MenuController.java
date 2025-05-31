package com.mooi.service.catalog.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menus")
@RequiredArgsConstructor
public class MenuController {

//    private final MenuService menuService;
//
//    @GetMapping
//    public ResponseEntity<List<MenuDto>> getAllMenus() {
//        return ResponseEntity.ok(menuService.findAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<MenuDto> getMenu(@PathVariable Long id) {
//        return ResponseEntity.ok(menuService.findById(id));
//    }
//
//    @PostMapping
//    public ResponseEntity<MenuDto> createMenu(@RequestBody MenuDto dto) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(menuService.create(dto));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<MenuDto> updateMenu(@PathVariable Long id, @RequestBody MenuDto dto) {
//        return ResponseEntity.ok(menuService.update(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
//        menuService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
}