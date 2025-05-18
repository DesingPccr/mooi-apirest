package com.mooi.service.apigateway;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;

@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    @Bean
    public ApplicationRunner printRoutes(RouteLocator locator) {
        return args -> {
            locator.getRoutes().subscribe(route -> {
                System.out.println("Loaded route: " + route.getId() + " -> " + route.getUri());
            });
        };
    }
}
