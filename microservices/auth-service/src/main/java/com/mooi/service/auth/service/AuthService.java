package com.mooi.service.auth.service;

import com.mooi.service.auth.dto.AuthRequest;
import com.mooi.service.auth.dto.LoginRequestDto;
import com.mooi.service.auth.dto.SignupRequest;
import com.mooi.service.auth.model.Profile;
import com.mooi.service.auth.model.Users;
import com.mooi.service.auth.repository.ProfileRepository;
import com.mooi.service.auth.repository.UserRepository;
//import com.mooi.service.auth.util.JwtUtil;
//import com.mooi.shared.security.config.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {
    Logger logger = org.slf4j.LoggerFactory.getLogger(AuthService.class);

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ProfileRepository profileRepo;

//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JwtUtil jwtUtil;


    public String login(AuthRequest request) {
//        Users user = userRepo.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid credentials");
//        }
//
//        return jwtUtil.generateToken(user.getEmail());
        return "hola";
    }

    public void signup(SignupRequest request) {
//        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already registered");
//        }
//
//        Users user = new Users();
//        user.setEmail(request.getEmail());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//
//        Profile profile = new Profile();
////        profile.setFullName(request.getFullName());
//        profile.setPhone(request.getPhone());
//        profile.setUser(user);
//
//        user.setProfile(profile);
//
//        userRepo.save(user); // cascades profile too
    }

//    public Users getUserFromToken(String token) {
//        String email = jwtUtil.extractEmail(token);
//        return userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
//    }
}
