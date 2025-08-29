package com.mooi.service.business.controller;

import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.service.BusinessService;
import com.mooi.shared.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/negocios")
@Validated
public class BusinessController {
    private final BusinessService businessService;

    private final JwtService jwtService;

    public BusinessController(BusinessService businessService, JwtService jwtService) {
        this.businessService = businessService;
        this.jwtService = jwtService;
    }


    @GetMapping("/me")
    public List<BusinessDto> getMyBusinesses(HttpServletRequest request) {
        // Extraer token del header
        String token = jwtService.resolveToken(request);
        Long userId = jwtService.extractUserId(token);
        if (userId == null) {
            return List.of();
        }

        return businessService.listByOwnerId(userId);
    }

    

    
}
