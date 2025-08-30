package com.mooi.service.business.controller;

import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.dto.business.BusinessBranchesDto;
import com.mooi.service.business.dto.business.BusinessRequest;
import com.mooi.service.business.dto.business.BusinessBranchesRequest;
import com.mooi.service.business.service.BusinessService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import com.mooi.shared.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    // Registrar un negocio
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<String>> createBusiness(@RequestBody BusinessRequest body, HttpServletRequest servletRequest) {
        // Establecer el ownerId desde el JWT
        String token = jwtService.resolveToken(servletRequest);
        Long userId = jwtService.extractUserId(token);
        body.setOwnerId(userId);
        businessService.create(body);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                MessageConstants.BUSINESS_REGISTERED_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }

    // Crear una sucursal
    @PostMapping("/{businessId}/branches/create")
    public ResponseEntity<ApiResponse<String>> createBranch(@PathVariable Long businessId, @RequestBody BusinessBranchesRequest body, HttpServletRequest servletRequest) {
        // Establecer el ownerId desde el JWT
        String token = jwtService.resolveToken(servletRequest);
        Long userId = jwtService.extractUserId(token);
        // body.setOwnerId(userId);
        businessService.createBranch(userId, businessId, body);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                MessageConstants.BUSINESS_BRANCH_REGISTERED_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }

    // Listar sucursales de un negocio por UUID
    @GetMapping("/{businessGuid}/branches")
    public ResponseEntity<ApiResponse<List<BusinessBranchesDto>>> listBranches(
            @PathVariable UUID businessGuid,
            HttpServletRequest servletRequest
    ) {
        String token = jwtService.resolveToken(servletRequest);
        Long userId = jwtService.extractUserId(token);
        List<BusinessBranchesDto> data = businessService.listBranchesByBusinessGuid(userId, businessGuid);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Sucursales obtenidas correctamente",
                data,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }
}
