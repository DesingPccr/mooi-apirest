package com.mooi.service.catalog.controller;


import com.mooi.service.catalog.dto.PaisDto;
import com.mooi.service.catalog.service.PaisService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping("/paises")
    public List<PaisDto> listarPaises() {
        return paisService.obtenerTodos();
    }
}
