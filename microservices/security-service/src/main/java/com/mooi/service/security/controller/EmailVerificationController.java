package com.mooi.service.security.controller;

import com.mooi.service.security.model.EmailVerificationCode;
import com.mooi.service.security.model.User;
import com.mooi.service.security.repository.EmailVerificationCodeRepository;
import com.mooi.service.security.repository.UserRepository;
import com.mooi.service.security.security.CustomUserDetails;
import com.mooi.service.security.security.jwt.JwtService;
import com.mooi.service.security.service.EmailVerificationService;
import com.mooi.service.security.service.NotificationPublisher;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@RestController
@RequestMapping("/auth/email")
@RequiredArgsConstructor
@Validated
public class EmailVerificationController {

    private final UserRepository userRepository;
    private final EmailVerificationService emailVerificationService;
    private final EmailVerificationCodeRepository codeRepository;
    private final NotificationPublisher notificationPublisher;
    private final JwtService jwtService;

    @GetMapping("/send")
    public ResponseEntity<ApiResponse<String>> sendOrResendActivation(@AuthenticationPrincipal CustomUserDetails userDetails) {
        if (userDetails == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(
                            false,
                            MessageConstants.USER_NOT_AUTHENTICATED,
                            null,
                            "/auth/email/send",
                            HttpStatus.UNAUTHORIZED.value()
                    ));
        }

        String email = userDetails.getUser().getEmail();
        User user = userRepository.findByEmailWithRolesAndPermissions(email.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException(MessageConstants.USER_NOT_FOUND));

        // Buscar último código no usado y evaluar expiración
        EmailVerificationCode codeEntity = codeRepository
                .findTopByUserIdAndUsedFalseOrderByIdDesc(user.getId())
                .filter(c -> c.getExpiresAt().isAfter(Instant.now()))
                .orElseGet(() -> emailVerificationService.createVerificationCode(user));

        // Firmar un token con el código (en vez de exponer el código plano)
        String token = Jwts.builder()
                .setSubject(user.getEmail())
                .claim("code", codeEntity.getCode())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(15, ChronoUnit.MINUTES)))
                .signWith(jwtService.getKey(), SignatureAlgorithm.HS256)
                .compact();

        // Construir link de activación (el front o el email puede resolver el host)
        String activationLink = "/api/auth/email/activate?token=" + token;

        // Enviar email usando notification-service (reutilizamos el campo activationCode para enviar el token)
        notificationPublisher.sendWelcomeEmail(user.getEmail(), user.getProfile().getFirstName(), activationLink);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        true,
                        MessageConstants.EMAIL_VERIFICATION_SENT,
                        null,
                        "/auth/email/send",
                        HttpStatus.OK.value()
                ));
    }

    @GetMapping("/activate")
    public ResponseEntity<ApiResponse<String>> activateAccount(@RequestParam("token") String token) {
        // Validar y extraer claims
        var claims = Jwts.parserBuilder()
                .setSigningKey(jwtService.getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        String email = claims.getSubject();
        String code = (String) claims.get("code");

        User user = userRepository.findByEmailWithRolesAndPermissions(email.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException(MessageConstants.USER_NOT_FOUND));

        boolean verified = emailVerificationService.verifyCode(user, code);
        if (!verified) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            false,
                            MessageConstants.EMAIL_VERIFICATION_INVALID,
                            null,
                            "/auth/email/activate",
                            HttpStatus.BAD_REQUEST.value()
                    ));
        }

        // Activar usuario
        user.setStatus("ACTIVE");
        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.OK)
                .location(URI.create("/auth/email/activate"))
                .body(new ApiResponse<>(
                        true,
                        MessageConstants.EMAIL_VERIFICATION_SUCCESS,
                        null,
                        "/auth/email/activate",
                        HttpStatus.OK.value()
                ));
    }
}
