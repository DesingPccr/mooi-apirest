package com.mooi.service.catalog.security.config;

import com.mooi.shared.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                                .requestMatchers(
                                        "/roles/public/**"
                                ).permitAll()
                                .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); // <- Aquí se aplica el filtro JWT

        return http.build();
    }

//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {
//        return http
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/roles/public/**").permitAll()
//                        .anyRequest().authenticated()
//                )
//                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//                .build();
//    }
}

//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
////    String[] resources = new String[] { "/include/**", "/js/**", "/css/**", "/paises/public","/country/public", "/region/public", "/roles/public", "/names/public", "/swagger-ui/**", "/v3/api-docs/**" };
//
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////        http.authorizeHttpRequests((authorizeRequests) -> authorizeRequests
////                        .requestMatchers(resources).permitAll()
////                        .anyRequest().permitAll())
////                .csrf(AbstractHttpConfigurer::disable);
////        return http.build();
////    }
////@Bean
////public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
////    http
////            .csrf(AbstractHttpConfigurer::disable)
////            .authorizeHttpRequests(authorize -> authorize
////                            .requestMatchers(
////                                    "/country/public",
////                                    "/region/public",
////                                    "/roles/public",
////                                    "/menus/public",
////                                    "/permissions/public",
////                                    "/policies/public"
//////                            "/auth/me",
//////                            "/js/**",
//////                            "/css/**",
//////                            "/include/**"
////                            ).permitAll()
////                            .anyRequest().authenticated()
////            )
////            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); // <- Aquí se aplica el filtro JWT
////
////    return http.build();
////}
//}
