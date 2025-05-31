package com.mooi.service.security.security.jwt;

import com.mooi.service.security.dto.RolesDto;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.model.User;
import com.mooi.service.security.model.UserRole;
import com.mooi.shared.constants.AuthConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    Logger logger = org.slf4j.LoggerFactory.getLogger(JwtService.class);


//    public String generateToken(User user) {
//        Instant issuedAt = Instant.now();
//        Instant expiresAt = issuedAt.plus(Duration.ofHours(AuthConstants.ACCESS_WEB_TOKEN_EXPIRATION_HOURS));
//        return Jwts.builder()
//                .setSubject(user.getId().toString())
//                .claim("username", user.getUsername())
//                .claim("role", user.getRole().getName())
//                .claim("email", user.getEmail())
//                .claim("country", user.getProfile().getCountryName())
//                .claim("permissions", "")
//                .claim("profileId", user.getProfile().getId())
//                .setIssuedAt(Date.from(issuedAt))
//                .setExpiration(Date.from(expiresAt))
//                .setId(UUID.randomUUID().toString())
//                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
public String generateToken(User user) {
    Instant issuedAt = Instant.now();
    Instant expiresAt = issuedAt.plus(Duration.ofHours(AuthConstants.ACCESS_WEB_TOKEN_EXPIRATION_HOURS));

//    List<RolesDto> roles = user.getRoles().stream()
//            .map(Role::getName)
//            .toList();

    List<RolesDto> roles = user.getUserRoles().stream().map(userRole -> {
        Role role = userRole.getRole();
        RolesDto dto = new RolesDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDefault(userRole.isDefault());
        return dto;
    }).collect(Collectors.toList());

    List<String> permissions = user.getUserRoles().stream()
            .filter(UserRole::isDefault)
            .findFirst()
            .map(UserRole::getRole)
            .map(role -> role.getPermissions().stream()
                    .map(Permission::getName)
                    .distinct()
                    .toList()
            )
            .orElse(Collections.emptyList());

    return Jwts.builder()
            .setSubject(user.getId().toString())
            .claim("username", user.getUsername())
            .claim("email", user.getEmail())
            .claim("roles", roles)
            .claim("permissions", permissions)
            .claim("country", user.getProfile().getCountryName())
            .claim("profileId", user.getProfile().getId())
            .setIssuedAt(Date.from(issuedAt))
            .setExpiration(Date.from(expiresAt))
            .setId(UUID.randomUUID().toString()) // jti, útil para revocación
            .signWith(getSignInKey(), SignatureAlgorithm.HS256)
            .compact();
}


    public String generateRefreshToken(String username) {
        Instant issuedAt = Instant.now();
        Instant expiresAt = issuedAt.plus(AuthConstants.REFRESH_WEB_TOKEN_EXPIRATION_DAYS, ChronoUnit.DAYS);
        return Jwts.builder()
                .setSubject(username)
                .setId(UUID.randomUUID().toString()) // jti
                .setIssuedAt(Date.from(issuedAt))
                .setExpiration(Date.from(expiresAt))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignInKey() {
        return Keys.hmacShaKeyFor(AuthConstants.API_SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).get("email", String.class);
    }

    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenValid(String token, String expectedUsername) {
        logger.info("Validando token: {}", token);
        logger.info("Validando usuario: {}", expectedUsername);
        final String username = extractUsername(token);
        logger.info("Usuario extraído del token: {}", username);
        logger.info("Is token expired: {}", isTokenExpired(token));
        return (username.equals(expectedUsername) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
}
