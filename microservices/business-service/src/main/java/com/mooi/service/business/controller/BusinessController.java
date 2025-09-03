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
import org.springframework.http.MediaType;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
@RequestMapping("/negocios")
@Validated
@RequiredArgsConstructor
public class BusinessController {
    private final BusinessService businessService;
    private final JwtService jwtService;
    private final ObjectMapper objectMapper;

    @GetMapping("/me")
    public List<BusinessDto> getMyBusinesses(HttpServletRequest request) {
        Long userId = getAuthenticatedUserId(request);
        if (userId == null) {
            return List.of();
        }

        return businessService.listByOwnerId(userId);
    }

    // Registrar un negocio
    @PostMapping(value = "/create", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<ApiResponse<String>> createBusiness(MultipartHttpServletRequest servletRequest) {
        // Extraer partes del multipart
        String data = servletRequest.getParameter("data");
        if (data == null || data.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    "Missing 'data' part",
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }

        List<MultipartFile> images = servletRequest.getFiles("images");
        String[] imageLocationsArr = servletRequest.getParameterValues("imageLocations");
        List<String> imageLocations = imageLocationsArr != null ? java.util.Arrays.asList(imageLocationsArr) : null;

        BusinessRequest body;
        try {
            body = objectMapper.readValue(data, BusinessRequest.class);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    "Invalid 'data' JSON payload",
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }

        Long userId = getAuthenticatedUserId(servletRequest);
        body.setOwnerId(userId);
        businessService.create(body, images, imageLocations);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                true,
                MessageConstants.BUSINESS_REGISTERED_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.CREATED.value()
        ));
    }

    // Crear una sucursal
    @PostMapping("/{businessId}/branches/create")
    public ResponseEntity<ApiResponse<String>> createBranch(@PathVariable Long businessId, @Valid @RequestBody BusinessBranchesRequest body, HttpServletRequest servletRequest) {
        Long userId = getAuthenticatedUserId(servletRequest);
        businessService.createBranch(userId, businessId, body);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                true,
                MessageConstants.BUSINESS_BRANCH_REGISTERED_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.CREATED.value()
        ));
    }

    // Listar sucursales de un negocio por UUID
    @GetMapping("/{businessGuid}/branches")
    public ResponseEntity<ApiResponse<List<BusinessBranchesDto>>> listBranches(
            @PathVariable UUID businessGuid,
            HttpServletRequest servletRequest
    ) {
        Long userId = getAuthenticatedUserId(servletRequest);
        List<BusinessBranchesDto> data = businessService.listBranchesByBusinessGuid(userId, businessGuid);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Sucursales obtenidas correctamente",
                data,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }

    private Long getAuthenticatedUserId(HttpServletRequest request) {
        String token = jwtService.resolveToken(request);
        return jwtService.extractUserId(token);
    }
}
