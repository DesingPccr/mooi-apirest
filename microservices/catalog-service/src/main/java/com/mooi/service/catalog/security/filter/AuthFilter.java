package com.mooi.service.catalog.security.filter;

import com.mooi.shared.constants.AuthConstants;
import com.mooi.shared.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class AuthFilter extends GenericFilterBean {

    private final JwtService jwtService;

    public AuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        String authHeader = httpRequest.getHeader("Authorization");

        if(authHeader != null) {
            String[] authHeaderArr = authHeader.split("Bearer ", 2);
            if(authHeaderArr.length > 1 && authHeaderArr[1] != null) {
                String token = authHeaderArr[1];
                try {
                    Claims claims = Jwts
                            .parserBuilder()
                            .setSigningKey(jwtService.getKey())
                            .build()
                            .parseClaimsJws(token)
                            .getBody();

                    httpRequest.setAttribute("userId", claims.get("userId"));
                } catch (Exception e) {
                    httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "invalid/expired token");
                    return;
                }
            } else {
                httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Acceso denegado, no tiene permisos suficientes para realizar esta acción.");
            }
        } else {
            httpResponse.sendError(HttpStatus.FORBIDDEN.value(), "Autorization token must be provided");
        }

        filterChain.doFilter(httpRequest, httpResponse);
    }
}

