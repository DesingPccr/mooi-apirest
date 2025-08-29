package com.mooi.service.catalog.controller;

//import com.mooi.service.catalog.dto.auth.AssignPermissionsDto;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.dto.ui.MenuRequest;
import com.mooi.service.catalog.service.ui.MenuService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/menus")
public class MenuController {

    private final Logger logger = org.apache.logging.log4j.LogManager.getLogger(MenuController.class);

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<MenuDto> getPrivate() {
        logger.info("GET /menus/private");
        return menuService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public MenuDto create(@RequestBody MenuDto dto) {
        return menuService.create(dto);
    }

    @PutMapping("/private/{guid}")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>> update(@PathVariable UUID guid,
                                                      @RequestBody MenuRequest request,
                                                      HttpServletRequest servletRequest) {
        try {
            menuService.update(guid, request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.MENU_EDIT_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.MENU_EDIT_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

//    @PutMapping("/private/{id}")
//    @PreAuthorize("hasRole('developer')")
//    public MenuDto update(@PathVariable Long id, @RequestBody MenuDto dto) {
//        return menuService.update(id, dto);
//    }

    @DeleteMapping("/private/{id}")
    @PreAuthorize("hasRole('developer')")
    public void delete(@PathVariable Long id) {
        menuService.delete(id);
    }

//    @PostMapping("/private/{id}/permissions")
//    public void assignPermissions(@RequestBody AssignPermissionsDto dto) { menuService.assignPermissions(dto.getTableId(), dto.getPermissionIds()); }
//
//    @DeleteMapping("/private/{menuId}/permissions/{permissionId}")
//    @PreAuthorize("hasRole('developer')")
//    public void removePermission(@PathVariable Long menuId,
//                                 @PathVariable Long permissionId) { menuService.removePermission(menuId, permissionId); }
}