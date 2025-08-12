package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.service.catalog.PreferenciaService;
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
@RequestMapping("/preferencia")
public class PreferenciaController {
    private final PreferenciaService preferenciaService;

    public PreferenciaController(PreferenciaService preferenciaService) {
        this.preferenciaService = preferenciaService;
    }

    @GetMapping("/public")
    public List<PreferenciaDto> getPublic() {
        return preferenciaService.getPublic();
    }

    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<PreferenciaDto> getPrivate() {
        return preferenciaService.getPrivate();
    }


    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> create(@RequestBody PreferenciaDto request,
                                                      HttpServletRequest servletRequest) {
        try {
            preferenciaService.create(request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.PREFERENCIA_REGISTERED_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.PREFERENCIA_REGISTER_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

    @PutMapping("/private/{guid}")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> update(@PathVariable UUID guid,
                                                      @RequestBody PreferenciaDto request,
                                                      HttpServletRequest servletRequest) {
        try {
            preferenciaService.update(guid, request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.PREFERENCIA_EDIT_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.PREFERENCIA_EDIT_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }
}
