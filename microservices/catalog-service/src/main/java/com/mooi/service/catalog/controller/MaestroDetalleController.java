package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.catalog.MaestroDetalleDto;
import com.mooi.service.catalog.service.catalog.MaestroDetalleService;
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
@RequestMapping("/maestro-detalle")
public class MaestroDetalleController {

    private final MaestroDetalleService maestroDetalleService;

    public MaestroDetalleController(MaestroDetalleService maestroDetalleService) {
        this.maestroDetalleService = maestroDetalleService;
    }

    @GetMapping("/public/by-maestro-name")
    public List<MaestroDetalleDto> getByMaestroName(@RequestParam("name") String name) {
        return maestroDetalleService.getPublicByCategoryName(name);
    }

    @GetMapping("/public/by-parent/{parentId}")
    public List<MaestroDetalleDto> getByParent(@PathVariable UUID parentGuid) {
        return maestroDetalleService.getPublicByParentId(parentGuid);
    }

    @GetMapping("/private/{guidMaestro}")
    @PreAuthorize("hasRole('developer')")
    public List<MaestroDetalleDto> getPrivate(@PathVariable UUID guidMaestro) {
        return maestroDetalleService.getPrivate(guidMaestro);
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> create(@RequestBody MaestroDetalleDto request, HttpServletRequest servletRequest) {
        try {
            maestroDetalleService.create(request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.MAESTRO_DETAIL_REGISTERED_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.MAESTRO_DETAIL_REGISTER_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

    @PutMapping("/private/{guid}")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> update(@PathVariable UUID guid,
                                                      @RequestBody MaestroDetalleDto request,
                                                      HttpServletRequest servletRequest) {
        try {
            maestroDetalleService.update(guid, request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.MAESTRO_DETAIL_EDIT_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.MAESTRO_DETAIL_EDIT_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }
}
