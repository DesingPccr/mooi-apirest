//package com.mooi.service.auth.util;
//
//import com.mooi.shared.constants.AuthConstants;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//import java.util.List;
//
//@Component
//public class JwtUtil {
//    private final byte[] SECRET_KEY_BYTES = AuthConstants.API_SECRET_KEY.getBytes();
//
//    public String extractUsername(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    @SuppressWarnings("unchecked")
//    public List<String> extractRoles(String token) {
//        Object roles = getClaims(token).get("roles");
//        if (roles instanceof List<?>) {
//            return (List<String>) roles;
//        }
//        return null;
//    }
//
//    public boolean validateToken(String token) {
//        try {
//            getClaims(token);
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public String generateToken(String email) {
//        return Jwts.builder()
//                .setSubject(email)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
//                .signWith(Keys.hmacShaKeyFor(SECRET_KEY_BYTES), SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    public String extractEmail(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    private Claims getClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY_BYTES))
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//}
