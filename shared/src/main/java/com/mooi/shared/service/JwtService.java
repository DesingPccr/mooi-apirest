package com.mooi.shared.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.List;

//@Component
@Service
public class JwtService {
//    private final static Logger log = LoggerFactory.getLogger(JwtService.class);
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final Key key;

    public JwtService(@Value("${security.jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public Key getKey() {
        return key;
    }

    /**
     * Extrae el token del header Authorization: Bearer ...
     */
    public String resolveToken(HttpServletRequest request) {
        logger.info("===> START resolveToken <===");
        String bearer = request.getHeader("Authorization");
        if (bearer != null && bearer.startsWith("Bearer ")) {
            return bearer.substring(7);
        }
        return null;
    }

    /**
     * Valida el token (firma y expiración).
     */
    public boolean validateToken(String token) {
        try {
            Claims claims = getAllClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Extrae el userId (asumiendo que lo guardaste en el claim "userId").
     */
    public Long extractUserId(String token) {


        logger.info("token to extract userId: " + token);
        Claims claims = getAllClaims(token);

        logger.info("Claims del token: " + claims);

        String sub = claims.getSubject(); // obtiene "142"
        logger.info("sub: " + sub);
        return (sub != null) ? Long.valueOf(sub) : null;
//        return 12L;
    }

    /**
     * Extrae roles/permisos si los pusiste en el claim "roles".
     */
    public String[] extractRoles(String token) {
        logger.info("token to extract roles: " + token);
        Claims claims = getAllClaims(token);
        logger.info("Claims del token: " + claims);
        Object rolesClaim = claims.get("roles");
        String[] roles;
        if (rolesClaim instanceof List<?>) {
            List<?> list = (List<?>) rolesClaim;
            roles = list.stream().map(Object::toString).toArray(String[]::new);
        } else if (rolesClaim instanceof String[]) {
            roles = (String[]) rolesClaim;
        } else if (rolesClaim instanceof String) {
            roles = new String[] { (String) rolesClaim };
        } else {
            roles = new String[0];
        }

        return  roles;
    }

    /**
     * Obtiene todos los claims.
     */
    private Claims getAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
