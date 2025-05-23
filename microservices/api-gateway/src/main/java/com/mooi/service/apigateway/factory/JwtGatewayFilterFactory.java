//package com.mooi.service.apigateway.factory;
//
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//
//@Slf4j
//@Component
//public class JwtGatewayFilterFactory extends AbstractGatewayFilterFactory<JwtGatewayFilterFactory.Config> {
//
//    public JwtGatewayFilterFactory() {
//        super(Config.class);
//    }
//
//    public static class Config {
//        // Puedes poner configuración si quieres, si no, vacío
//    }
//
//    @Override
//    public GatewayFilter apply(Config config) {
//        return (exchange, chain) -> {
//            String path = exchange.getRequest().getPath().toString();
//
//            if (path.equals("/paises/mobile") || path.equals("/api/v1/user/login")) {
//                return chain.filter(exchange);
//            }
//
//            String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
//
//            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//                return exchange.getResponse().setComplete();
//            }
//
//            String jwt = authHeader.substring(7);
//
//            try {
//                if (!jwtValido(jwt)) {
//                    throw new RuntimeException("JWT inválido");
//                }
//            } catch (Exception e) {
//                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//                return exchange.getResponse().setComplete();
//            }
//
//            return chain.filter(exchange);
//        };
//    }
//
//    private boolean jwtValido(String token) {
//
//        final String API_SECRET_KEY = "fcbad4229ec660a94614dd9a1fa94ec7868c699fa8a521352712e5262b9fbe13";
//        byte[] SECRET_KEY_BYTES = API_SECRET_KEY.getBytes();
//
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY_BYTES))// clave secreta o key publica según algoritmo
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (JwtException e) {
//            log.warn("Token JWT inválido: {}", e.getMessage());
//            return false;
//        }
//    }
//}
//
