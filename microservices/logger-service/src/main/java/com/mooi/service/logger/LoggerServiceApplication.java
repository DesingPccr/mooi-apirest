package com.mooi.service.logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.mooi.service.logger",          // el paquete local de este microservicio
        "com.mooi.shared.security"   // el paquete de beans compartidos
})
public class LoggerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoggerServiceApplication.class, args);
    }
}