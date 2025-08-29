package com.mooi.service.security;

//import com.mooi.service.security.security.filter.AuthFilter;
import com.mooi.service.security.security.jwt.JwtService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class SecurityServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(SecurityServiceApplication.class, args);
    }

//    @Bean
//    public FilterRegistrationBean<AuthFilter> filterRegistrationBean(JwtService jwtService) {
//        FilterRegistrationBean<AuthFilter> registrationBean = new FilterRegistrationBean<>();
//        AuthFilter authFilter = new AuthFilter(jwtService);
//        registrationBean.setFilter(authFilter);
//        registrationBean.addUrlPatterns("/auth/password/**");
//        registrationBean.addUrlPatterns("/auth/me");
//        registrationBean.addUrlPatterns("/access/sidebar");
//        registrationBean.addUrlPatterns("/access/permissions");
//        return registrationBean;
//    }
}