package com.mooi.service.security.security.config;

import com.mooi.service.security.security.filter.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
//    String[] resources = new String[] { "/include/**", "/js/**", "/css/**", "/auth/register", "/auth/login", "/auth/logout" };

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests((authorizeRequests) -> authorizeRequests
//                        .requestMatchers(resources).permitAll()
//                        .anyRequest().permitAll())
//                .csrf(AbstractHttpConfigurer::disable);
//        return http.build();
//    }
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
    http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authorize -> authorize
                    .requestMatchers(
                            "/auth/register",
                            "/auth/login",
                            "/auth/logout",
                            "/auth/test-error",
//                            "/auth/me",
                            "/auth/token/refresh"
//                            "/js/**",
//                            "/css/**",
//                            "/include/**"
                    ).permitAll()
                    .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); // <- Aquí se aplica el filtro JWT

    return http.build();
}


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}