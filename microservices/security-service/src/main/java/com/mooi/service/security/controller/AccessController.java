package com.mooi.service.security.controller;

import com.mooi.service.security.dto.response.MenuGroupResponse;
import com.mooi.service.security.dto.response.MenuItemResponse;
import com.mooi.service.security.model.Menu;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.model.User;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.security.jwt.JwtService;
import com.mooi.service.security.service.AccessService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AccessController {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(AccessController.class);

//    private final JwtService jwtService;

    private final AccessService accessService;

    @GetMapping("/access/sidebar/{roleGuid}")
    public ResponseEntity<?> getSidebar(
            @PathVariable UUID roleGuid,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            HttpServletRequest request) {
        try{
            if (userDetails == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
                        false,
                        MessageConstants.USER_NOT_AUTHENTICATED,
                        null,
                        request.getRequestURI(),
                        HttpStatus.UNAUTHORIZED.value()
                ));
            }

//            User user = userDetails.getUser();
//            Role role = user.getDefaultUserRole().orElseThrow(() ->
//                    new IllegalStateException("Usuario sin rol por defecto")).getRole();
//
//            List<Menu> menus = role.getSuperAdmin()
//                    ? accessService.getMenuSuperAdmin()
//                    : accessService.getMenuByUserGuid(user.getGuid());

            List<Menu> menus = accessService.getMenuByRoleGuid(roleGuid);

            // Agrupar hijos por padre
            Map<Menu, List<Menu>> grouped = menus.stream()
                    .filter(menu -> menu.getParent() != null)
                    .collect(Collectors.groupingBy(Menu::getParent));

            // Ordenar padres e hijos por "order"
            List<MenuGroupResponse> sidebar = menus.stream()
                    .filter(menu -> menu.getParent() == null)
                    .sorted(Comparator.comparing(Menu::getMenuOrder))
                    .map(parent -> {
                        List<MenuItemResponse> items = grouped.getOrDefault(parent, Collections.emptyList()).stream()
                                .sorted(Comparator.comparing(Menu::getMenuOrder))
                                .map(child -> new MenuItemResponse(
                                        child.getName(),
                                        child.getIcon(),
                                        child.getLink()
                                        // child.getPermissions().stream().map(Permission::getName).toList()
                                ))
                                .toList();

                        return new MenuGroupResponse(
                                parent.getName(),
                                parent.getIcon(),
                                // parent.getPermissions().stream().map(Permission::getName).toList(),
                                items
                        );
                    })
                    .toList();

            return ResponseEntity.ok(sidebar);
        } catch (Exception e) {
            logger.error("Error in AccessçSidebar: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ApiResponse<>(
                            false,
                            "Error al obtener el usuario actual",
                            null,
                            request.getRequestURI(),
                            HttpStatus.INTERNAL_SERVER_ERROR.value()
                    )
            );
        }
    }


//    @GetMapping("/access/sidebar")
//    public ResponseEntity<?> getSidebar(@AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest) {
//        if (userDetails == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.USER_NOT_AUTHENTICATED,
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.UNAUTHORIZED.value()
//            ));
//        }
//        List<Menu> menus = List.of();
//
//        User user = userDetails.getUser();
//        Role role = user.getDefaultUserRole().get().getRole();
//        if( role.getSuperAdmin() ) {
//            menus = accessService.getMenuSuperAdmin();
//        } else {
//            menus = accessService.getMenuByUserGuid(user.getGuid());
//        }
//
//        // Agrupar hijos por padre
//        Map<Menu, List<Menu>> grouped = menus.stream()
//                .filter(menu -> menu.getParent() != null)
//                .collect(Collectors.groupingBy(Menu::getParent));
//
//        // Asegurarse de que los padres e hijos estén ordenados por 'menu_order'
//        List<MenuGroupResponse> sidebar = menus.stream()
//                .filter(menu -> menu.getParent() == null)
//                .sorted(Comparator.comparing(Menu::getOrder)) // Ordenar padres
//                .map(parent -> {
//                    List<Menu> children = grouped.getOrDefault(parent, Collections.emptyList()).stream()
//                            .sorted(Comparator.comparing(Menu::getOrder)) // Ordenar hijos
//                            .toList();
//
//                    List<MenuItemResponse> items = children.stream()
//                            .map(child -> new MenuItemResponse(child.getName(), child.getIcon(), child.getLink(), child.getPermissions().stream().map(Permission::getName).toList()))
//                            .toList();
//
//                    return new MenuGroupResponse(parent.getName(), parent.getIcon(), parent.getPermissions().stream().map(Permission::getName).toList(), items);
//                })
//                .toList();
//
//        return ResponseEntity.ok(sidebar);
//    }
}
