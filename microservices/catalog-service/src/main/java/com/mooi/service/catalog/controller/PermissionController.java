package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.dto.auth.PermissionRequest;
import com.mooi.service.catalog.service.auth.PermissionService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<PermissionDto> getPrivate() {
        return permissionService.getPrivate();
    }


//    @PostMapping("/private")
//    @PreAuthorize("hasRole('developer')")
//    public ResponseEntity<ApiResponse<String>> create(@RequestBody PermissionRequest request,
//                                                      HttpServletRequest servletRequest) {
//        try {
//            permissionService.create(request);
//            return ResponseEntity.ok(new ApiResponse<>(
//                    true,
//                    MessageConstants.MENU_REGISTERED_SUCCESS,
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.OK.value()
//            ));
//        }  catch (Exception ex) {
////            logger.error(MessageConstants.USER_REGISTER_ERROR + ex.getMessage());
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.MENU_REGISTER_ERROR + ex.getMessage(),
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.BAD_REQUEST.value()
//            ));
//        }
//    }
//
//    @DeleteMapping("/private")
//    @PreAuthorize("hasRole('developer')")
//    public ResponseEntity<ApiResponse<String>> delete(@RequestBody PermissionRequest request,
//                                                      HttpServletRequest servletRequest) {
//        try {
//            permissionService.delete(request);
//            return ResponseEntity.ok(new ApiResponse<>(
//                    true,
//                    MessageConstants.MENU_DELETE_SUCCESS,
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.OK.value()
//            ));
//        }  catch (Exception ex) {
////            logger.error(MessageConstants.USER_REGISTER_ERROR + ex.getMessage());
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.MENU_DELETE_ERROR + ex.getMessage(),
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.BAD_REQUEST.value()
//            ));
//        }
//    }
}
