package com.mooi.service.security.controller;

import com.mooi.service.security.dto.AuthRequest;
import com.mooi.service.security.dto.ProfileDto;
import com.mooi.service.security.dto.RoleDto;
import com.mooi.service.security.dto.SignupRequest;
import com.mooi.service.security.dto.response.UserResponse;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.model.User;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.service.AuthService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
@Slf4j
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody SignupRequest request,
                                                        HttpServletRequest servletRequest
                                                        ) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                true,
                MessageConstants.USER_REGISTERED_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.CREATED.value()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody AuthRequest request,
                                                     HttpServletRequest servletRequest) {
        Map<String, String> response = authService.login(request);

        ResponseCookie cookie = ResponseCookie.from("refreshToken", response.get("refreshToken"))
                .httpOnly(true)
                .secure(true) // usar true en producción con HTTPS
                .path("/api/")
                .maxAge(Duration.ofDays(7))
                .sameSite("Strict")
                .build();

        ApiResponse<String> apiResponse = new ApiResponse<>(
                true,
                MessageConstants.LOGIN_SUCCESS,
                response.get("accessToken"),
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(apiResponse);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            HttpServletRequest request
    ) {
        if (userDetails == null) {
            log.warn("Current user is null");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    new ApiResponse<>(
                            false,
                            MessageConstants.USER_NOT_AUTHENTICATED,
                            null,
                            request.getRequestURI(),
                            HttpStatus.UNAUTHORIZED.value()
                    )
            );
        }

        User user = userDetails.getUser();

        List<RoleDto> roles = user.getUserRoles().stream()
                .map(userRole -> {
                    Role role = userRole.getRole();
                    RoleDto dto = new RoleDto();
                    dto.setId(role.getId());
                    dto.setName(role.getName());
                    dto.setDescription(role.getDescription());
                    dto.setDefault(userRole.isDefault());
                    dto.setGuid(role.getGuid());
                    return dto;
                }).collect(Collectors.toList());

        ProfileDto profileDto = new ProfileDto(user.getProfile());

        UserResponse response = new UserResponse(
                user.getId().toString(),
                user.getUsername(),
                user.getEmail(),
                user.getDefaultUserRole()
                        .map(ur -> ur.getRole().getGuid())
                        .orElse(null),
                user.getDefaultUserRole()
                        .map(ur -> ur.getRole().getName())
                        .orElse(null),
                user.getStatus(),
                user.getCreatedAt(),
                profileDto,
                roles
        );

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                MessageConstants.LOGIN_SUCCESS,
                response,
                request.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest servletRequest, HttpServletResponse response) {
        servletRequest.getSession().invalidate();

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                MessageConstants.LOGOUT_SUCCESS,
                null,
                servletRequest.getRequestURI(),
                HttpStatus.OK.value()
        ));
    }

}
