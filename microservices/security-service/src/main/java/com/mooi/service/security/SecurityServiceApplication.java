package com.mooi.service.security;

import com.mooi.service.security.security.filter.AuthFilter;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class SecurityServiceApplication {
    private static final Logger logger = LoggerFactory.getLogger(SecurityServiceApplication.class);


    public static void main(String[] args) {
        SpringApplication.run(SecurityServiceApplication.class, args);
    }

    @PostConstruct
    public void logOnStartup() {
        logger.info("SecurityServiceApplication se ha iniciado correctamente y está reportando a SEQ.");
    }

    @Bean
    public FilterRegistrationBean<AuthFilter> filterRegistrationBean() {
        FilterRegistrationBean<AuthFilter> registrationBean = new FilterRegistrationBean<>();
        AuthFilter authFilter = new AuthFilter();
        registrationBean.setFilter(authFilter);
        registrationBean.addUrlPatterns("/auth/password/**");
        registrationBean.addUrlPatterns("/auth/me");
        registrationBean.addUrlPatterns("/access/sidebar");
        registrationBean.addUrlPatterns("/access/permissions");
        return registrationBean;
    }
}