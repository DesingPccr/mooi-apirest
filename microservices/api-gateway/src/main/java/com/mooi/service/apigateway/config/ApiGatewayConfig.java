//package com.mooi.service.apigateway.config;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//@RequiredArgsConstructor
//public class ApiGatewayConfig {
//
////    private final JwtGatewayFilter jwtGatewayFilter;
//
//    @Bean
//    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
//        return builder.routes()
//                .route("catalog-service", r -> r.path("/api/catalog/**")
//                        .filters(f -> f.filter(jwtGatewayFilter)) // <- ESTA LÍNEA
//                        .uri("http://catalog-service:8082"))
//                .build();
////        return builder.routes()
////                .route("catalog-service", r -> r.path("/api/v1/catalog/**")
////                        .filters(f -> f.filter(jwtGatewayFilter))
////                        .uri("http://catalog-service:8082")) // cambia por el servicio real
////                .route("auth-service", r -> r.path("/api/v1/auth/**")
////                        .filters(f -> f.filter(jwtGatewayFilter))
////                        .uri("http://auth-service:8083")) // cambia por el servicio real
////                .build();
//    }
//}
