package com.mooi.service.business.controller;

import com.mooi.service.business.dto.business.NegocioDto;
import com.mooi.service.business.service.NegocioService;
import com.mooi.shared.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/business")
@Validated
public class BusinessController {
    private final NegocioService negocioService;

    private final JwtService jwtService;

    private static final Logger logger = LoggerFactory.getLogger(BusinessController.class);

    public BusinessController(NegocioService negocioService, JwtService jwtService) {
        this.negocioService = negocioService;
        this.jwtService = jwtService;
    }


    @GetMapping("/me")
    public List<NegocioDto> getMyBusinesses(HttpServletRequest request) {
        // Extraer token del header
        String token = jwtService.resolveToken(request);
        Long userId = jwtService.extractUserId(token); // solo el ID del usuario autenticado
        if (userId == null) {
            logger.warn("User ID not found in token");
            return List.of(); // o lanzar una excepción si prefieres
        }

        logger.info("User ID: " + userId);

        return negocioService.getBusinessesByUser(userId);
    }
}
