package com.mooi.service.catalog;

import com.mooi.service.catalog.security.filter.AuthFilter;
import com.mooi.shared.service.JwtService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;


//@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})

//@ComponentScan(basePackages = {
//        "com.mooi.service.catalog",          // el paquete local de este microservicio
//        "com.mooi.shared.security"   // el paquete de beans compartidos
//})
@SpringBootApplication(
        exclude = {UserDetailsServiceAutoConfiguration.class},
        scanBasePackages = {"com.mooi.service.catalog", "com.mooi.shared"}
)
public class CatalogServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CatalogServiceApplication.class, args);
    }

    @Bean
    public FilterRegistrationBean<AuthFilter> filterRegistrationBean(JwtService jwtService) {
        FilterRegistrationBean<AuthFilter> registrationBean = new FilterRegistrationBean<>();
        AuthFilter authFilter = new AuthFilter(jwtService);
        registrationBean.setFilter(authFilter);
        registrationBean.addUrlPatterns("/paises/admin");
        registrationBean.addUrlPatterns("/country/private/**");
        registrationBean.addUrlPatterns("/region/private/**");
        registrationBean.addUrlPatterns("/roles/private/**");
        registrationBean.addUrlPatterns("/names/admin");
        return registrationBean;
    }
}