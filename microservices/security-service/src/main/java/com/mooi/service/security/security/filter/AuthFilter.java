//package com.mooi.service.security.security.filter;
//
//import com.mooi.service.security.security.jwt.JwtService;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.apache.logging.log4j.Logger;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.GenericFilterBean;
//
//import java.io.IOException;
//
//@Component
//public class AuthFilter extends GenericFilterBean {
//
//    private Logger logger = org.apache.logging.log4j.LogManager.getLogger(AuthFilter.class);
//
//    private final JwtService jwtService;
//
//    public AuthFilter(JwtService jwtService) {
//        this.jwtService = jwtService;
//    }
//
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
//        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
//
//        String authHeader = httpRequest.getHeader("Authorization");
//
//        if(authHeader != null) {
//            String[] authHeaderArr = authHeader.split("Bearer ", 2);
//            if(authHeaderArr.length > 1 && authHeaderArr[1] != null) {
//                String token = authHeaderArr[1];
//                try {
//                    Claims claims = Jwts
//                            .parserBuilder()
//                            .setSigningKey(jwtService.getKey())
//                            .build()
//                            .parseClaimsJws(token)
//                            .getBody();
//                    logger.info("claims: {}", claims);
//                    logger.info("userId: {}", claims.get("userId"));
//                    httpRequest.setAttribute("userId", claims.get("userId"));
//                } catch (Exception e) {
//                    httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "invalid/expired token");
//                    return;
//                }
//            } else {
//                httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Acceso denegado, no tiene permisos suficientes para realizar esta acción.");
//            }
//        } else {
//            httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Autorization token must be provided");
//        }
//
//        filterChain.doFilter(httpRequest, httpResponse);
//    }
//}
