package com.mooi.shared.security;

import com.mooi.shared.service.JwtService;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * Servicio de utilidad para validar y extraer claims de JWT.
 */
@Component
public class JwtTokenValidator {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(JwtTokenValidator.class);

    JwtService jwtService;
//    private final String secretKey = "your-256-bit-secret"; // Reemplaza con valor real

    JwtTokenValidator(JwtService _jwtService) {
        this.jwtService = _jwtService;
    }

    public boolean validateToken(String token) {
        // Validación real con io.jsonwebtoken o similar
        //return true; // Dummy logic
        return jwtService.validateToken(token);
    }

    public String extractUsername(String token) {
        // Extracción real desde el claim 'sub'
        return "user@example.com"; // Dummy
    }

    public List<String> extractRoles(String token) {
        // Extracción real desde el claim 'roles'
        //return List.of("ROLE_USER");
        String[] roles = this.jwtService.extractRoles(token);
        logger.info("Roles del token: " + Arrays.toString(roles));
        return Arrays.asList(roles);
    }
}
