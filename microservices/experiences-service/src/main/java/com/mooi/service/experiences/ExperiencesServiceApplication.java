package com.mooi.service.experiences;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication(scanBasePackages = {"com.mooi.service.experiences",
        "com.mooi.shared"
})
public class ExperiencesServiceApplication {
    public static void main(String[] args) {

        SpringApplication.run(ExperiencesServiceApplication.class, args);
    }
}
