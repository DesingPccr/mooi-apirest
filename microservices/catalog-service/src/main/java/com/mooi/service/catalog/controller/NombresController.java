package com.mooi.service.catalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/names")
public class NombresController {

    private static final List<String> NAMES = Arrays.asList("Anna", "Bob", "Charlie", "Diana", "Eve", "Frank");

    @GetMapping("/public")
    public ResponseEntity<List<String>> getPublicNames() {
        return ResponseEntity.ok(getRandomNames());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<List<String>> getAdminNames() {
        return ResponseEntity.ok(getRandomNames());
    }

    private List<String> getRandomNames() {
        return NAMES.subList(0, new Random().nextInt(NAMES.size() - 1) + 1);
    }
}
