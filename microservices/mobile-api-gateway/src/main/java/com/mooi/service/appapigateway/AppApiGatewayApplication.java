package com.mooi.service.appapigateway;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;

@SpringBootApplication
public class AppApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(AppApiGatewayApplication.class, args);
    }

    @Bean
    public ApplicationRunner printRoutes(RouteLocator locator) {
        return args -> {
            locator.getRoutes().subscribe(route -> {
                System.out.println("Loaded route AppApiGatewayApplicacion: " + route.getId() + " -> " + route.getUri());
            });
        };
    }
}
