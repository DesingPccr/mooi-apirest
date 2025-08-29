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
import net.logstash.logback.argument.StructuredArguments;
import org.slf4j.*;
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
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody SignupRequest request,
                                                        HttpServletRequest servletRequest
                                                        ) {
        try {
            authService.register(request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.USER_REGISTERED_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            logger.error(MessageConstants.USER_REGISTER_ERROR + ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.USER_REGISTER_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody AuthRequest request,
                                                     HttpServletRequest servletRequest) {

        logger.info("==> Start /login");
        try {
            logger.info("call to authService.login");
            Map<String, String> response = authService.login(request);
            logger.info("call to authService.login -> response: {}", response);

            logger.info("call to responseCookie");

            ResponseCookie cookie = ResponseCookie.from("refreshToken", response.get("refreshToken"))
                    .httpOnly(true)
                    .secure(true) // usar true en producción con HTTPS
                    .path("/api/")
                    .maxAge(Duration.ofDays(7))
                    .sameSite("Strict")
                    .build();

            logger.info("call to responseCookie -> cookie: {}", cookie);

            ApiResponse<String> apiResponse = new ApiResponse<>(
                    true,
                    MessageConstants.LOGIN_SUCCESS,
                    response.get("accessToken"),
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            );

            logger.info("call to responseCookie -> apiResponse: {}", apiResponse.getMessage());

            logger.info("call to return ResponseEntity.ok");

            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(apiResponse);

        }  catch (Exception ex) {
            logger.warn(
                    "Login fallido para usuario '{}': {}",
                    request.getEmail(),
                    ex.getMessage(),
                    StructuredArguments.keyValue("user_id", request.getEmail()),
                    StructuredArguments.keyValue("session_id", "N/A"),
                    StructuredArguments.keyValue("tags", new String[]{"LOGIN_ERROR", "SECURITY"}),
                    StructuredArguments.keyValue("service", "security-service"),
                    StructuredArguments.keyValue("environment", "docker")
            );

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.LOGIN_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            HttpServletRequest request
    ) {
        try {
            if (userDetails == null) {
                logger.warn("Current user is null");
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

        } catch (Exception e) {
            logger.error("Error in getCurrentUser: ", e);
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

//    public ResponseEntity<?> getCurrentUser(
//            @AuthenticationPrincipal CustomUserDetails userDetails,
//            HttpServletRequest request
//    ) {
//        logger.info("==> /me");
//
//        if (userDetails == null) {
//            logger.warn("Current user is null");
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
//                    new ApiResponse<>(
//                            false,
//                            MessageConstants.USER_NOT_AUTHENTICATED,
//                            null,
//                            request.getRequestURI(),
//                            HttpStatus.UNAUTHORIZED.value()
//                    )
//            );
//        }
//
//        logger.info("Current user: " + userDetails.getUsername());
//
//        User user = userDetails.getUser();
//
//        logger.info("Current user: {}", user.getUsername());
//
//        List<RoleDto> roles = user.getUserRoles().stream()
//                .map(userRole -> {
//                    Role role = userRole.getRole();
//                    RoleDto dto = new RoleDto();
//                    dto.setId(role.getId());
//                    dto.setName(role.getName());
//                    dto.setDescription(role.getDescription());
//                    dto.setDefault(userRole.isDefault());
//                    return dto;
//                }).collect(Collectors.toList());
//
//
//        // Cargar explícitamente el perfil antes de usarlo en DTO
//        ProfileDto profileDto = new ProfileDto(user.getProfile());
//
//        logger.info("Roles: {}", roles);
//        logger.info("Profile: {}", profileDto);
//
//        UserResponse response = new UserResponse(
//                user.getId().toString(),
//                user.getUsername(),
//                user.getEmail(),
//                user.getDefaultUserRole()
//                        .map(ur -> ur.getRole().getName())
//                        .orElse("ROL_USER"),
//                user.getStatus().toString(),
//                user.getCreatedAt(),
//                profileDto,
//                roles
//        );
//
//        logger.info("Response: {}", response);
//
//        return ResponseEntity.ok(new ApiResponse<>(
//                true,
//                MessageConstants.LOGIN_SUCCESS,
//                response,
//                request.getRequestURI(),
//                HttpStatus.OK.value()
//        ));
//    }


//    @GetMapping("/me")
//    public ResponseEntity<?> getCurrentUser(
//            @AuthenticationPrincipal CustomUserDetails userDetails,
//            HttpServletRequest request
//    ) {
//
//        logger.info(("Entrè en /me"));
//        if (userDetails == null) {
//            logger.warn("Current user is null");
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.USER_NOT_AUTHENTICATED,
//                    null,
//                    request.getRequestURI(),
//                    HttpStatus.UNAUTHORIZED.value()
//            ));
//        }
//
//        logger.info("Current user: {}", userDetails.getUser().getUsername());
//        logger.info(userDetails.getUsername());
//
//        User user = userDetails.getUser();
//
//        List<String> roleNames = user.getRoles().stream()
//                .map(Role::getName)
//                .toList();
//
//        logger.info("Roles: {}", roleNames);
//
//        UserResponse response = new UserResponse(
//                user.getId().toString(),
//                user.getUsername(),
//                user.getEmail(),
//                user.getStatus().toString(),
//                user.getCreatedAt(),
//                user.getProfile(),
//                roleNames
//        );
//
//
//        return ResponseEntity.ok(new ApiResponse<>(
//                true,
//                MessageConstants.LOGIN_SUCCESS,
//                response,
//                request.getRequestURI(),
//                HttpStatus.OK.value()
//        ));
//    }


//    @GetMapping("/me")
//    public ResponseEntity<?> getCurrentUser(@AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest servletRequest) {
//
//        if (userDetails == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse<>(
//                    false,
//                    MessageConstants.USER_NOT_AUTHENTICATED,
//                    null,
//                    servletRequest.getRequestURI(),
//                    HttpStatus.BAD_REQUEST.value()
//            ));
//        }
//
//        User user = userDetails.getUser();
//        UserResponse response = new UserResponse(
//                user.getId().toString(),
//                user.getUsername(),
//                user.getEmail(),
//                user.getStatus(),
//                user.getCreatedAt(),
//                user.getProfile(),
//                user.getRoles()
//        );
//        return ResponseEntity.ok(new ApiResponse<>(
//                true,
//                MessageConstants.LOGIN_SUCCESS,
//                response,
//                servletRequest.getRequestURI(),
//                HttpStatus.OK.value()
//        ));
//    }

//    @PostMapping("/logout")
//    public ResponseEntity<?> logout(HttpServletRequest request) {
//        String token = jwtUtils.extractToken(request);
//        tokenBlacklistService.blacklistToken(token);
//        return ResponseEntity.ok("Logout exitoso");
//    }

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
