package com.mooi.service.security.controller;

import com.mooi.service.security.model.User;
import com.mooi.service.security.model.UserRole;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.service.AccessService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class PermissionController {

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

        Optional<UserRole> defaultRole = user.getDefaultUserRole();
        List<String> permissions = new ArrayList<>();

        if (defaultRole.isPresent()) {
            Long roleId = defaultRole.get().getRole().getId();
            permissions = accessService.getPermissionsForUser(roleId);
        }

        return ResponseEntity.ok(permissions);
    }
}
