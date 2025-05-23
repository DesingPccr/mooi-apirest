//package com.mooi.service.apigateway.filter;
//
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//
//@Slf4j
//@Component("JwtGatewayFilter")
//public class JwtGatewayFilter implements GatewayFilter, Ordered {
//
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {
//        String path = exchange.getRequest().getPath().toString();
//
//        // Rutas públicas que no requieren validación
//        if (path.equals("/api/v1/catalog/paises/mobile") || path.equals("/api/v1/user/login")) {
//            return chain.filter(exchange);
//        }
//
//        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            log.warn("Falta token JWT o formato inválido");
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        String jwt = authHeader.substring(7);
//
//        // Aquí deberías validar el JWT (solo estructura por ahora)
//        try {
//            // Valida tu token con tu librería JWT (p.ej. jjwt)
//            // Ejemplo de pseudo-validación (realiza implementación real):
//            if (!jwtValido(jwt)) {
//                throw new RuntimeException("JWT inválido");
//            }
//        } catch (Exception e) {
//            log.error("JWT inválido: {}", e.getMessage());
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        return chain.filter(exchange);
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
//
////
////    private boolean jwtValido(String token) {
////        // Aquí va la lógica real con tu librería jjwt o similar
////        return token.length() > 10; // Ejemplo placeholder
////    }
//
//    @Override
//    public int getOrder() {
//        return 1; // Prioridad del filtro
//    }
//}
//
////public class JwtApiGatewayFilter implements Filter {
////
////    @Override
////    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
////            throws IOException, ServletException {
////
////        HttpServletRequest req = (HttpServletRequest) request;
////        HttpServletResponse res = (HttpServletResponse) response;
////
////        // Aquí puedes agregar lógica, ejemplo para permitir CORS básico:
////        res.setHeader("Access-Control-Allow-Origin", "*");
////        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
////        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
////
////        // Si es OPTIONS (preflight), responde OK rápido
////        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
////            res.setStatus(HttpServletResponse.SC_OK);
////            return;
////        }
////
////        // Continúa con la cadena de filtros
////        chain.doFilter(request, response);
////    }
////}
//
////public class JwtApiGatewayFilter implements JwtApiGatewayFilter {
////
////    @Override
////    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
////        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
////        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
////
////        byte[] SECRET_KEY_BYTES = AuthConstants.API_SECRET_KEY.getBytes();
////
////        String authHeader = httpRequest.getHeader("Authorization");
////
////        if(authHeader != null) {
////            String[] authHeaderArr = authHeader.split("Bearer ", 2);
////            if(authHeaderArr.length > 1 && authHeaderArr[1] != null) {
////                String token = authHeaderArr[1];
////                try {
////
////                    Claims claims = Jwts.parserBuilder()
////                            .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY_BYTES))
////                            .build()
////                            .parseClaimsJws(token)
////                            .getBody();
////
////                    httpRequest.setAttribute("userId", claims.get("userId"));
////                } catch (Exception e) {
////                    httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "invalid/expired token");
////                    return;
////                }
////            } else {
////                httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Acceso denegado, no tiene permisos suficientes para realizar esta acción.");
////            }
////        } else {
////            httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Autorization token must be provided");
////        }
////
////        filterChain.doFilter(httpRequest, httpResponse);
////    }
////}