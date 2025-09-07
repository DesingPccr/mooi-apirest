package com.mooi.service.promotions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.mooi.service.promotions",
        "com.mooi.shared"
})
public class PromotionsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PromotionsServiceApplication.class, args);
    }
}
