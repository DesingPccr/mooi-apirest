package com.mooi.service.business.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mooi.service.business.dto.menu.MenuCreateRequest;
import com.mooi.service.business.dto.menu.MenuDto;
import com.mooi.service.business.service.MenuService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.util.List;

@RestController
@RequestMapping("/menus")
@Validated
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;
    private final ObjectMapper objectMapper;

    @PostMapping(value = "/create", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<ApiResponse<Long>> createMenu(MultipartHttpServletRequest servletRequest) {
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

        MultipartFile image = servletRequest.getFile("image");

        MenuCreateRequest body;
        try {
            body = objectMapper.readValue(data, MenuCreateRequest.class);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    "Invalid 'data' JSON payload",
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }

        Long id = menuService.create(body, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                true,
                MessageConstants.MENU_REGISTERED_SUCCESS,
                id,
                servletRequest.getRequestURI(),
                HttpStatus.CREATED.value()
        ));
    }

    @GetMapping("/branches/{branchId}")
    public ResponseEntity<ApiResponse<List<MenuDto>>> listByBranch(@PathVariable Long branchId, HttpServletRequest servletRequest) {
        List<MenuDto> data = menuService.listByBranch(branchId);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Menús obtenidos correctamente",
                data,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }
}
