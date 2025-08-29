//package com.mooi.service.security.security.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Configuration
//public class CorsConfig {
//
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//
//        // Permitir orígenes específicos (ajustar según el entorno)
//        configuration.setAllowedOriginPatterns(Arrays.asList(
//            "http://localhost:*",
//            "https://localhost:*",
//            "https://mooibusiness.com",
//            "https://*.mooibusiness.com"
//        ));
//
//        // Permitir métodos HTTP
//        configuration.setAllowedMethods(Arrays.asList(
//            "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
//        ));
//
//        // Permitir headers
//        configuration.setAllowedHeaders(Arrays.asList(
//            "Authorization",
//            "Content-Type",
//            "X-Requested-With",
//            "Accept",
//            "Origin",
//            "Access-Control-Request-Method",
//            "Access-Control-Request-Headers"
//        ));
//
//        // Permitir credenciales (cookies, headers de autorización)
//        configuration.setAllowCredentials(true);
//
//        // Tiempo de cache para preflight requests
//        configuration.setMaxAge(3600L);
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//
//        return source;
//    }
//}