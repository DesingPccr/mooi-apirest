package com.mooi.service.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

//    private final JwtAuthenticationManager jwtAuthManager;
//    private final JwtSecurityContextRepository securityContextRepo;

//    public SecurityConfig(JwtAuthenticationManager jwtAuthManager,
//                          JwtSecurityContextRepository securityContextRepo) {
//        this.jwtAuthManager = jwtAuthManager;
//        this.securityContextRepo = securityContextRepo;
//    }

//    @Bean
//    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
//        return http
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable) // 💥 Desactiva login por popup
//                .formLogin(ServerHttpSecurity.FormLoginSpec::disable) // 💥 Desactiva formulario de login
//                .securityContextRepository(securityContextRepo)
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/api/catalog/public/**").permitAll()
//                        .anyExchange().authenticated()
//                )
//                .build();
//    }

//    @Bean
//    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
//        return http
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/catalog/public/**").permitAll()
//                        .anyExchange().authenticated()
//                )
//                .securityContextRepository(securityContextRepo)
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
//                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
//                .build();
//    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/catalog/public/**").permitAll()
//                        .anyExchange().authenticated()
//                )
                .authorizeExchange(exchange -> exchange.anyExchange().permitAll()) // Permitir TODO
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .build();
    }


}