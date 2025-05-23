package com.mooi.service.catalog;

import com.mooi.service.catalog.security.filter.AuthFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;


//@SpringBootApplication
//@ComponentScan(basePackages = {
//        "com.mooi.shared"    // para escanear configuraciones/servicios compartidos
//})
@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class CatalogServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CatalogServiceApplication.class, args);
    }

//    @Bean
//    public FilterRegistrationBean<JwtAuthFilter> filterRegistrationBean() {
//        FilterRegistrationBean<JwtAuthFilter> registrationBean = new FilterRegistrationBean<>();
//        JwtAuthFilter jwtAuthFilter = new JwtAuthFilter();
//        registrationBean.setFilter(jwtAuthFilter);
//        registrationBean.addUrlPatterns("/catalog/*");
//        return registrationBean;
//    }

    @Bean
    public FilterRegistrationBean<AuthFilter> filterRegistrationBean() {
        FilterRegistrationBean<AuthFilter> registrationBean = new FilterRegistrationBean<>();
        AuthFilter authFilter = new AuthFilter();
        registrationBean.setFilter(authFilter);
        registrationBean.addUrlPatterns("/paises/admin");
        registrationBean.addUrlPatterns("/names/admin");
//        registrationBean.addUrlPatterns("/api/v1/email/*");
//        registrationBean.addUrlPatterns("/api/v1/negocio/*");
//        registrationBean.addUrlPatterns("/api/v1/mantenimiento/**");
        return registrationBean;
    }

}