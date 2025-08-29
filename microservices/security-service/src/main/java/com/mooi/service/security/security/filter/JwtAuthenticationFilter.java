package com.mooi.service.security.security.filter;

import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.security.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    Logger logger = org.slf4j.LoggerFactory.getLogger(this.getClass());

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
        logger.info("Processing request for path: {}", path);
        
        // Permitir rutas públicas sin procesamiento JWT
        if (isPublicPath(path)) {
            logger.info("Public path detected, skipping JWT processing: {}", path);
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            logger.info("No Authorization header or invalid format for path: {}", path);
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);
        String username = jwtService.extractUsername(token); // Asegúrate que esto funcione

        logger.info("=== JWT AUTHENTICATION FILTER ===");
        logger.info("Email: {}", username);

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);
            logger.info("User details: {}", userDetails);
            logger.info("User details authorities: {}", userDetails.getEmail());
            if (jwtService.isTokenValid(token, userDetails.getEmail())) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
    
    private boolean isPublicPath(String path) {
        return path.equals("/auth/register") ||
               path.equals("/auth/login") ||
               path.equals("/auth/logout") ||
               path.equals("/auth/test-error") ||
               path.equals("/auth/token/refresh");
    }
}
