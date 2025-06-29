package com.mooi.service.security.service;

import com.mooi.service.security.dto.AuthRequest;
import com.mooi.service.security.dto.RoleDto;
import com.mooi.service.security.dto.SignupRequest;
import com.mooi.service.security.model.*;
import com.mooi.service.security.repository.ProfileRepository;
import com.mooi.service.security.repository.UserRepository;
import com.mooi.service.security.security.jwt.JwtService;
import com.mooi.service.security.util.clients.CatalogServiceClient;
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
import java.util.*;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Service
@Transactional
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepo;
    private final ProfileRepository profileRepo;
    private final PasswordEncoder passwordEncoder;
    private final CatalogServiceClient catalogServiceClient;
    private final JwtService jwtService;


    public Map<String, String> login(AuthRequest request) {
        logger.info("AuthService - login");
        String email = request.getEmail().toLowerCase();

        User user = userRepo.findByEmailWithRolesAndPermissions(email)
                .orElseThrow(() -> new BusinessException(MessageConstants.INVALID_CREDENTIALS));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(MessageConstants.INVALID_CREDENTIALS);
        }

        Map<String, String> response = new HashMap<>();
        response.put("accessToken", jwtService.generateToken(user));
        response.put("refreshToken", jwtService.generateRefreshToken(user.getEmail()));

        return response;
    }

    @Transactional
    public void register(SignupRequest request) {
        String email = request.getEmail().toLowerCase();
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
        Profile profile = getProfile(request); // crea el profile desde el request
        profileRepo.save(profile);

        // Crear el usuario y asociar el profile
        User user = buildUser(request, profile); // asegura que user.setProfile(profile) está hecho
        userRepo.save(user); // se guarda antes de crear UserRole, así tiene su ID

        // Obtener entidad Role desde BD
        logger.info("roleId: ", roleDto.getId());
        Role role = new Role();
        role.setId(roleDto.getId());
//        Role role = catalogServiceClient.findById(roleDto.getId())
//                .orElseThrow(() -> new BusinessException("Rol no encontrado en BD"));

        // Crear el ID compuesto
        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId());

        // Crear la relación UserRole
        UserRole userRole = new UserRole();
        userRole.setId(userRoleId);
        userRole.setUser(user);
        userRole.setRole(role);
        userRole.setDefault(true);

        // Asociar
        user.getUserRoles().add(userRole);

        // Guardar el usuario actualizado con roles
        userRepo.save(user); // o userRoleRepo.save(userRole) si manejas separado
    }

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

        String domain = email.substring(email.indexOf("@") + 1);
        if (!isDomainValid(domain)) {
            throw new BusinessException(MessageConstants.EMAIL_DOMAIN_NOT_VALID);
        }
    }

    private static String getUserName() {
        Random random = new Random();
        int number = random.nextInt(100000);
        return "user-" + String.format("%05d", number);
    }

    private static boolean isDomainValid(String domain) {
        Hashtable<String, String> env = new Hashtable<>();
        env.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");

        try {
            DirContext dirContext = new InitialDirContext(env);
            Attributes attrs = dirContext.getAttributes(domain, new String[]{"MX"});
            String mxValue = (String) attrs.get("MX").get();

            return (attrs.get("MX") != null && !mxValue.equals("0 localhost."));
        } catch (Exception e) {
            return false;
        }
    }
}


//public class AuthService {
//    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AuthService.class);
//
//    private final UserRepository userRepo;
//    private final ProfileRepository profileRepo;
//    private final PasswordEncoder passwordEncoder;
//    private final CatalogServiceClient catalogServiceClient;
//    private final JwtService jwtService;
//
//
//    public String login(AuthRequest request) {
//        String email = request.getEmail().toLowerCase();
//
//        User user = userRepo.findByEmailOrIdentityDocument(email)
//                .orElseThrow(() -> new BusinessException(MessageConstants.INVALID_CREDENTIALS));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new BusinessException(MessageConstants.INVALID_CREDENTIALS);
//        }
//
//        return jwtService.generateToken(user);
//    }
//
//
//    public String register(SignupRequest request) {
//
//        String email = request.getEmail().toLowerCase();
//        validateEmail(email);
//
//        if (userRepo.findByEmail(email).isPresent()) {
//            logger.error(MessageConstants.EMAIL_ALREADY_REGISTERED);
//            throw new BusinessException(MessageConstants.EMAIL_ALREADY_REGISTERED);
//        }
//
//        RolesDto roleDto = catalogServiceClient.getRoleByName(request.getRole());
//        if (roleDto == null) {
//            throw new BusinessException(MessageConstants.ROLE_NOT_FOUND);
//        }
//        Role role = getRole(roleDto);
//
//        Optional<Profile> optionalProfile = profileRepo.findByIdentityDocument(request.getIdentityDocument());
//        Profile profile = optionalProfile.orElseGet(() -> profileRepo.save(getProfile(request)));
//
//        if (optionalProfile.isPresent() &&
//                userRepo.findByRoleAndProfile(role.getId(), profile.getId()).isPresent()) {
//            logger.error(MessageConstants.USER_ALREADY_REGISTERED);
//            throw new BusinessException(MessageConstants.USER_ALREADY_REGISTERED);
//        }
//
//        User user = buildUser(request, profile, role);
//        userRepo.save(user);
//
//        return jwtService.generateToken(user);
//    }
//
//    private User buildUser(SignupRequest request, Profile profile, Role role) {
//        User user = new User();
//        user.setUsername(request.getUsername());
//        user.setEmail(request.getEmail());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//        user.setProfile(profile);
//        user.setRole(role);
//        return user;
//    }
//
//    private static Role getRole(RolesDto dto) {
//        Role role = new Role();
//        role.setId(dto.getId());
//        role.setName(dto.getName());
//        role.setDescription(dto.getDescription());
//        return role;
//    }
//
//    private static Profile getProfile(SignupRequest request) {
//        Profile profile = new Profile();
//
//        profile.setFirstName(request.getFistName());
//        profile.setLastName(request.getLastName());
//        profile.setProfileImage(request.getProfileImage());
//        profile.setIdentityDocument(request.getIdentityDocument());
//        profile.setIdentityDocumentImage(request.getIdentityDocumentImage());
//        profile.setPhone(request.getPhone());
//        profile.setCountryName(request.getCountry());
//        return profile;
//    }
//
//    private void validateEmail(String email) {
//        if (email == null || email.isBlank()) {
//            throw new BusinessException(MessageConstants.EMAIL_REQUIRED);
//        }
//
//        Pattern pattern = Pattern.compile("^(.+)@(.+)$");
//        if (!pattern.matcher(email).matches()) {
//            throw new BusinessException(MessageConstants.EMAIL_NOT_VALID);
//        }
//
//        String domain = email.substring(email.indexOf("@") + 1);
//        if (!isDomainValid(domain)) {
////            throw new RuntimeException("La dirección de correo no puede ser notificada");
//            throw new BusinessException(MessageConstants.EMAIL_DOMAIN_NOT_VALID);
//        }
//    }
//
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
//}
