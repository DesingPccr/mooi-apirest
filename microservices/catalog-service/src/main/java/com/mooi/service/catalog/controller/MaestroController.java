package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.catalog.MaestroDto;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.service.catalog.MaestroService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/maestro")
public class MaestroController {
    private final MaestroService maestroService;

    public MaestroController(MaestroService maestroService) {
        this.maestroService = maestroService;
    }

    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<MaestroDto> getPrivate() {
        return maestroService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> create(@RequestBody MaestroDto request,
                                                      HttpServletRequest servletRequest) {
        try {
            maestroService.create(request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.MAESTRO_REGISTERED_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.MAESTRO_REGISTER_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

    @PutMapping("/private/{guid}")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> update(@PathVariable UUID guid,
                                                      @RequestBody MaestroDto request,
                                                      HttpServletRequest servletRequest) {
        try {
            maestroService.update(guid, request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.MAESTRO_EDIT_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.MAESTRO_EDIT_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }
}
