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
import com.mooi.shared.constants.StatusConstants;
import com.mooi.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Service
@Transactional
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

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

        logger.info("User Email" + user.getEmail());
        logger.info("User name" + user.getUsername());
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            logger.warn("Incorrect password");

            throw new BusinessException(MessageConstants.INVALID_CREDENTIALS);
        }
        Map<String, String> response = new HashMap<>();
        response.put("accessToken", jwtService.generateToken(user));
        logger.info("User Token" + response.getOrDefault("accessToken", ""));
        response.put("refreshToken", jwtService.generateRefreshToken(user.getId().toString()));

        return response;
    }

    @Transactional
    public void register(SignupRequest request) {
        String email = request.getEmail().toLowerCase();
        logger.info("--===> Inicio de creación de cuenta para Email" + email);
        validateEmail(email);

        RoleDto roleDto = catalogServiceClient.getRoleByName(RolesConstants.ROLE_BUSINESS_OWNER);
        if (roleDto == null) {
            throw new BusinessException(MessageConstants.ROLE_NOT_FOUND);
        }

        Optional<User> existingUser = userRepo.findByEmailAndIdentity(email, request.getIdentityDocument());
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            if (user.getEmail().equalsIgnoreCase(email)) {
                throw new BusinessException(MessageConstants.EMAIL_ALREADY_REGISTERED);
            }
            if (user.getProfile().getIdentityDocument().equals(request.getIdentityDocument())) {
                throw new BusinessException(MessageConstants.USER_ALREADY_REGISTERED);
            }
        }

        // Primero crear y guardar el profile
        logger.info("Primero crear y guardar el profile");
        Profile profile = getProfile(request); // crea el profile desde el request
        profileRepo.save(profile);

        // Crear el usuario y asociar el profile
        logger.info("Crear el usuario y asociar el profile");
        User user = buildUser(request, profile); // asegura que user.setProfile(profile) está hecho
        userRepo.save(user); // se guarda antes de crear UserRole, así tiene su ID

        // Obtener entidad Role desde BD
        Role role = new Role();
        role.setId(roleDto.getId());
//        Role role = catalogServiceClient.findById(roleDto.getId())
//                .orElseThrow(() -> new BusinessException("Rol no encontrado en BD"));

        // Crear el ID compuesto
        logger.info("Crear el ID compuesto");
        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId());


        // Crear la relación UserRole
        logger.info("Crear la relación UserRole");
        UserRole userRole = new UserRole();
        userRole.setId(userRoleId);
        userRole.setUser(user);
        userRole.setRole(role);
        userRole.setDefault(true);

        // Asociar
        logger.info("Asociar UserRole al usuario");
        user.getUserRoles().add(userRole);

        // Guardar el usuario actualizado con roles
        logger.info("Guardar el usuario actualizado con roles");
        User userSaved = userRepo.save(user); // o userRoleRepo.save(userRole) si manejas separado

        // Generar y guardar el código de verificación
        logger.info("Generar y guardar el código de verificación");
        EmailVerificationCode verificationCode = emailVerificationService.createVerificationCode(userSaved);
        logger.info("Codigo de verificación generado: " + verificationCode.getCode());

        // Notificacion con RabbitMQ
//        logger.info("Notificación de bienvenida enviada a RabbitMQ");
//        notificationPublisher.sendWelcomeEmail(userSaved.getEmail(), userSaved.getProfile().getFirstName(), verificationCode.getCode());
        logger.info(">> Preparando envío de mensaje a RabbitMQ...");
        try {
            notificationPublisher.sendWelcomeEmail(userSaved.getEmail(), userSaved.getProfile().getFirstName(), verificationCode.getCode());
            logger.info(">> Mensaje enviado a RabbitMQ correctamente.");
        } catch (Exception e) {
            logger.error(">> Error al enviar mensaje a RabbitMQ", e);
        }

        // Guardamos la notificación de Bienvenida
        logger.info("Guardamos la notificación de Bienvenida");
        Notifications notification = Notifications.builder()
                .user(userSaved)
                .type("WELCOME")
                .subject("Bienvenido a Mooi")
                .message("<h1>¡Hola!</h1><p>Gracias por registrarte en <strong>Mooi</strong>.</p>")
                .channel("EMAIL")
                .isRead(false)
                .isSent(false)
                .createdAt(LocalDateTime.now())
                .build();

        notificationsRepo.save(notification);
    }

//    private String getActivationCode(){
//        Random random = new Random();
//        int code = random.nextInt(999999); // Genera un número entre 0 y 999999
//        return String.format("%06d", code); // Formatea a 6 dígitos con ceros a la izquierda
//    }

    private Role RoleDtoToEntity(RoleDto dto) {
        Role role = new Role();
        role.setId(dto.getId());
        role.setName(dto.getName());
        role.setDescription(dto.getDescription());
        role.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return role;
    }

    private User buildUser(SignupRequest request, Profile profile) {
        User user = new User();
        user.setUsername(getUserName());
        user.setEmail(request.getEmail());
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

    private static Profile getProfile(SignupRequest request) {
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

        Pattern pattern = Pattern.compile("^(.+)@(.+)$");
        if (!pattern.matcher(email).matches()) {
            throw new BusinessException(MessageConstants.EMAIL_NOT_VALID);
        }

//        String domain = email.substring(email.indexOf("@") + 1);
//        if (!isDomainValid(domain)) {
//            throw new BusinessException(MessageConstants.EMAIL_DOMAIN_NOT_VALID + ", Email: " + email);
//        }
    }

    private static String getUserName() {
        Random random = new Random();
        int number = random.nextInt(100000);
        return "user-" + String.format("%05d", number);
    }

//    private static boolean isDomainValid(String domain) {
//        Hashtable<String, String> env = new Hashtable<>();
//        env.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
//
//        try {
//            DirContext dirContext = new InitialDirContext(env);
//            Attributes attrs = dirContext.getAttributes(domain, new String[]{"MX"});
//            String mxValue = (String) attrs.get("MX").get();
//
//            return (attrs.get("MX") != null && !mxValue.equals("0 localhost."));
//        } catch (Exception e) {
//            return false;
//        }
//    }
}