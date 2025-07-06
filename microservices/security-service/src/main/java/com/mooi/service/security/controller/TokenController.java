package com.mooi.service.security.controller;

import com.mooi.service.security.dto.RefreshTokenRequest;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.security.jwt.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth/token")
public class TokenController {
    private final JwtService jwtService;

    public TokenController(JwtService jwtService) { this.jwtService = jwtService; }


    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request, @AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest) {
        String refreshToken = request.getRefreshToken();

        if (!jwtService.isTokenValid(refreshToken, userDetails.getUser().getEmail())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired refresh token");
        }

        String username = jwtService.extractUsername(refreshToken);
        String newAccessToken = jwtService.generateToken(userDetails.getUser());

        Map<String, String> response = new HashMap<>();
        response.put("accessToken", newAccessToken);

        return ResponseEntity.ok(response);

    }
//
//    @PostMapping("/validate")
//    public ResponseEntity<?> validateToken(@RequestBody TokenValidationRequest request) { ... }
}