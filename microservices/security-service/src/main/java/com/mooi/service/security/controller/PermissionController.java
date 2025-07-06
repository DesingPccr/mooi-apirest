package com.mooi.service.security.controller;

import com.mooi.service.security.model.User;
import com.mooi.service.security.model.UserRole;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class PermissionController {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AccessController.class);

    private final JwtService jwtService;

    private final AccessService accessService;

    @GetMapping("/access/permissions")
    public ResponseEntity<?> getMyPermissions(@AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest) {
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
        logger.info("<UNK>:{}", user);

        Optional<UserRole> defaultRole = user.getDefaultUserRole();
        List<String> permissions = new ArrayList<>();

        if (defaultRole.isPresent()) {
            Long roleId = defaultRole.get().getRole().getId();
            logger.info("<UNK>:{}", roleId);
            permissions = accessService.getPermissionsForUser(roleId);
        }

        return ResponseEntity.ok(permissions);
    }


//    ✅ PermissionController (/permissions)
//    Gestiona los permisos asignables a roles o acciones específicas del sistema.
//
//    Método	Ruta	Descripción
//    GET	/permissions	Obtener todos los permisos
//    GET	/permissions/{id}	Obtener permiso por ID
//    POST	/permissions	Crear nuevo permiso
//    PUT	/permissions/{id}	Actualizar permiso
//    DELETE	/permissions/{id}	Eliminar permiso
}
