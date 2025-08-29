package com.mooi.shared.security;

import com.mooi.shared.service.JwtService;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * Servicio de utilidad para validar y extraer claims de JWT.
 */
@Component
public class JwtTokenValidator {


    JwtService jwtService;

    JwtTokenValidator(JwtService _jwtService) {
        this.jwtService = _jwtService;
    }

    public boolean validateToken(String token) {
        return jwtService.validateToken(token);
    }

    public String extractUsername(String token) {
        return "user@example.com"; // Dummy
    }

    public List<String> extractRoles(String token) {
        String[] roles = this.jwtService.extractRoles(token);
        return Arrays.asList(roles);
    }
}
