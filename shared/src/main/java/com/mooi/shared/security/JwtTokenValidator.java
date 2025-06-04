package com.mooi.shared.security;

import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Servicio de utilidad para validar y extraer claims de JWT.
 */
@Component
public class JwtTokenValidator {

    private final String secretKey = "your-256-bit-secret"; // Reemplaza con valor real

    public boolean validateToken(String token) {
        // Validación real con io.jsonwebtoken o similar
        return true; // Dummy logic
    }

    public String extractUsername(String token) {
        // Extracción real desde el claim 'sub'
        return "user@example.com"; // Dummy
    }

    public List<String> extractRoles(String token) {
        // Extracción real desde el claim 'roles'
        return List.of("ROLE_USER");
    }
}
