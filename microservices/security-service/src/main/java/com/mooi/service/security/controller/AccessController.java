package com.mooi.service.security.controller;

import com.mooi.service.security.dto.response.MenuGroupResponse;
import com.mooi.service.security.dto.response.MenuItemResponse;
import com.mooi.service.security.model.Menu;
import com.mooi.service.security.model.User;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.security.jwt.JwtService;
import com.mooi.service.security.service.AccessService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AccessController {
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AccessController.class);

    private final JwtService jwtService;

    private final AccessService accessService;
//
//
//    //✅ AccessController (/access)
////    Provee los permisos activos y el menú de navegación según el usuario autenticado o perfil.
////
@GetMapping("/access/sidebar")
public ResponseEntity<?> getSidebar(@AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest) {
    if (userDetails == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
                false,
                MessageConstants.USER_NOT_AUTHENTICATED,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.UNAUTHORIZED.value()
        ));
    }

    User user = userDetails.getUser();
    List<Menu> menus = accessService.getMenuByUserId(user.getId());

    // Agrupar hijos por padre
    Map<Menu, List<Menu>> grouped = menus.stream()
            .filter(menu -> menu.getParent() != null)
            .collect(Collectors.groupingBy(Menu::getParent));

    // Asegurarse de que los padres e hijos estén ordenados por 'menu_order'
    List<MenuGroupResponse> sidebar = menus.stream()
            .filter(menu -> menu.getParent() == null)
            .sorted(Comparator.comparing(Menu::getOrder)) // Ordenar padres
            .map(parent -> {
                List<Menu> children = grouped.getOrDefault(parent, Collections.emptyList()).stream()
                        .sorted(Comparator.comparing(Menu::getOrder)) // Ordenar hijos
                        .toList();

                List<MenuItemResponse> items = children.stream()
                        .map(child -> new MenuItemResponse(child.getName(), child.getIcon(), child.getLink()))
                        .toList();

                return new MenuGroupResponse(parent.getName(), parent.getIcon(), items);
            })
            .toList();

    return ResponseEntity.ok(sidebar);
}



//    @GetMapping("/access/sidebar")
//    public ResponseEntity<?> getSidebar(@AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest){
//        if (userDetails == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.USER_NOT_AUTHENTICATED,
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.UNAUTHORIZED.value()
//            ));
//        }
//
//        User user = userDetails.getUser();
//
//        List<Menu> menus = accessService.getMenuByUserId(user.getId());
//
//        List<MenuItemResponse> response = menus.stream()
//                .map(menu -> new MenuItemResponse(menu.getName(),  menu.getLink(), menu.getIcon(), menu.))
//                .toList();
//
//        return ResponseEntity.ok(response);
//    }
//    GET	/access/sidebar	Obtener el menú del sidebar
//    GET	/access/permissions	Obtener los permisos del usuario actual
//    GET	/access/roles	Obtener roles del usuario actual
}
