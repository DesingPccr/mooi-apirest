package com.mooi.service.security.security.jwt;

import com.mooi.service.security.dto.RoleDto;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.model.User;
import com.mooi.service.security.model.UserRole;
import com.mooi.shared.constants.AuthConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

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
@Service
public class JwtService {

//    @Value("${security.jwt.secret}")
    private final Key key;

    public JwtService(@Value("${security.jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public Key getKey() {
        return key;
    }

public String generateToken(User user) {
    Instant issuedAt = Instant.now();
    Instant expiresAt = issuedAt.plus(Duration.ofHours(AuthConstants.ACCESS_WEB_TOKEN_EXPIRATION_HOURS));

    List<RoleDto> roles = user.getUserRoles().stream().map(userRole -> {
        Role role = userRole.getRole();
        RoleDto dto = new RoleDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDefault(userRole.isDefault());
        return dto;
    }).collect(Collectors.toList());

//    List<String> permissions = user.getUserRoles().stream()
//            .filter(UserRole::isDefault)
//            .findFirst()
//            .map(UserRole::getRole)
//            .map(role -> role.getPermissions().stream()
//                    .map(Permission::getName)
//                    .distinct()
//                    .toList()
//            )
//            .orElse(Collections.emptyList());

    return Jwts.builder()
            .setSubject(user.getId().toString())
            .claim("username", user.getUsername())
            .claim("email", user.getEmail())
            .claim("roles", roles)
//            .claim("permissions", permissions)
            .claim("country", user.getProfile().getCountry())
            .claim("profileId", user.getProfile().getId())
            .setIssuedAt(Date.from(issuedAt))
            .setExpiration(Date.from(expiresAt))
            .setId(UUID.randomUUID().toString()) // jti, útil para revocación
            .signWith(this.key, SignatureAlgorithm.HS256)
            .compact();
}


    public String generateRefreshToken(String userId) {
        Instant issuedAt = Instant.now();
        Instant expiresAt = issuedAt.plus(AuthConstants.REFRESH_WEB_TOKEN_EXPIRATION_DAYS, ChronoUnit.DAYS);
        return Jwts.builder()
                .setSubject(userId)
                .setId(UUID.randomUUID().toString()) // jti
                .setIssuedAt(Date.from(issuedAt))
                .setExpiration(Date.from(expiresAt))
                .signWith(this.key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return getAllClaims(token).get("email", String.class);
    }

    public Date extractExpiration(String token) {
        return getAllClaims(token).getExpiration();
    }

    private Claims getAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenValid(String token, String expectedUsername) {
        final String username = extractUsername(token);
        return (username.equals(expectedUsername) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
}
