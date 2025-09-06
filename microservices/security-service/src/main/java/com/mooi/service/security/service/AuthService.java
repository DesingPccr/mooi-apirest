package com.mooi.service.security.service;

import com.mooi.service.security.dto.AuthRequest;
import com.mooi.service.security.dto.RoleDto;
import com.mooi.service.security.dto.SignupRequest;
import com.mooi.service.security.model.*;
import com.mooi.service.security.repository.NotificationsRepository;
import com.mooi.service.security.repository.ProfileRepository;
import com.mooi.service.security.repository.UserRepository;
import com.mooi.service.security.security.jwt.JwtService;
import com.mooi.service.security.clients.CatalogServiceClient;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.constants.RolesConstants;
import com.mooi.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Service
@Transactional
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^(.+)@(.+)$");

    private final UserRepository userRepo;
    private final ProfileRepository profileRepo;
    private final NotificationsRepository notificationsRepo;
    private final PasswordEncoder passwordEncoder;
    private final CatalogServiceClient catalogServiceClient;
    private final EmailVerificationService emailVerificationService;
    private final JwtService jwtService;
    private final NotificationPublisher notificationPublisher;

    public Map<String, String> login(AuthRequest request) {
        String email = request.getEmail().toLowerCase();
        User user = userRepo.findByEmailWithRolesAndPermissions(email)
                .orElseThrow(() -> new BusinessException(MessageConstants.INVALID_CREDENTIALS));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            logger.warn("Incorrect password");

            throw new BusinessException(MessageConstants.INVALID_CREDENTIALS);
        }
        return Map.of(
                "accessToken", jwtService.generateToken(user),
                "refreshToken", jwtService.generateRefreshToken(user.getId().toString())
        );
    }

    @Transactional
    public void register(SignupRequest request) {
        String email = request.getEmail().toLowerCase();
        validateEmail(email);

        // 1) Validar rol y existencia de usuario
        RoleDto roleDto = catalogServiceClient.getRoleByName(RolesConstants.ROLE_BUSINESS_OWNER);
        Role role = ensureRoleExists(roleDto);
        ensureUserNotExists(email, request.getIdentityDocument());

        // 2) Crear y persistir perfil y usuario
        Profile profile = buildProfile(request);
        profileRepo.save(profile);

        User user = buildUser(request, profile);
        userRepo.save(user);

        // 3) Asignar rol por defecto y persistir
        User userSaved = assignDefaultRole(user, role);

        // 4) Generar código verificación y enviar email
        EmailVerificationCode verificationCode = generateVerificationCode(userSaved);
        sendWelcomeEmailSafe(userSaved, verificationCode.getCode());

        // 5) Registrar notificación de bienvenida
        Notifications notification = buildWelcomeNotification(userSaved);
        notificationsRepo.save(notification);
    }

    private User buildUser(SignupRequest request, Profile profile) {
        User user = new User();
        user.setUsername(generateUsername());
        user.setEmail(request.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setProfile(profile);

        Map<String, Object> jsonData = Map.of(
                "country", profile.getCountry(),
                "countryCode", profile.getCountryCode(),
                "region", profile.getRegion(),
                "city", profile.getCity()
        );

        user.setAttributes(jsonData);
        return user;
    }

    private Profile buildProfile(SignupRequest request) {
        Profile profile = new Profile();
        profile.setFirstName(request.getFistName());
        profile.setLastName(request.getLastName());
        profile.setProfileImage(request.getProfileImage());
        profile.setIdentityDocument(request.getIdentityDocument());
        profile.setIdentityDocumentImage(request.getIdentityDocumentImage());
        profile.setPhone(request.getPhone());
        profile.setCountry(request.getCountry());
        profile.setCountryCode(request.getCountryCode());
        profile.setDialCode(request.getDialCode());
        profile.setRegion(request.getRegion());
        profile.setCity(request.getCity());
        return profile;
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new BusinessException(MessageConstants.EMAIL_REQUIRED);
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new BusinessException(MessageConstants.EMAIL_NOT_VALID);
        }
    }

    private static String generateUsername() {
        Random random = new Random();
        int number = random.nextInt(100000);
        return "user-" + String.format("%05d", number);
    }

    // Helpers de dominio para mantener SRP y legibilidad
    private Role ensureRoleExists(RoleDto roleDto) {
        if (roleDto == null) {
            throw new BusinessException(MessageConstants.ROLE_NOT_FOUND);
        }
        Role role = new Role();
        role.setId(roleDto.getId());
        return role;
    }

    private void ensureUserNotExists(String email, String identityDocument) {
        Optional<User> existingUser = userRepo.findByEmailAndIdentity(email, identityDocument);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            if (user.getEmail().equalsIgnoreCase(email)) {
                throw new BusinessException(MessageConstants.EMAIL_ALREADY_REGISTERED);
            }
            if (user.getProfile() != null && identityDocument.equals(user.getProfile().getIdentityDocument())) {
                throw new BusinessException(MessageConstants.USER_ALREADY_REGISTERED);
            }
        }
    }

    private User assignDefaultRole(User user, Role role) {
        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId());

        UserRole userRole = new UserRole();
        userRole.setId(userRoleId);
        userRole.setUser(user);
        userRole.setRole(role);
        userRole.setDefault(true);

        user.getUserRoles().add(userRole);
        return userRepo.save(user);
    }

    private EmailVerificationCode generateVerificationCode(User user) {
        return emailVerificationService.createVerificationCode(user);
    }

    private void sendWelcomeEmailSafe(User user, String code) {
        try {
            notificationPublisher.sendWelcomeEmail(
                    user.getEmail(),
                    user.getProfile() != null ? user.getProfile().getFirstName() : null,
                    code
            );
        } catch (Exception e) {
            logger.error(">> Error al enviar mensaje a RabbitMQ", e);
        }
    }

    private Notifications buildWelcomeNotification(User user) {
        return Notifications.builder()
                .user(user)
                .type("WELCOME")
                .subject("Bienvenido a Mooi")
                .message("<h1>¡Hola!</h1><p>Gracias por registrarte en <strong>Mooi</strong>.</p>")
                .channel("EMAIL")
                .isRead(false)
                .isSent(false)
                .createdAt(LocalDateTime.now())
                .build();
    }
}