package com.mooi.service.auth.controller;

import com.mooi.service.auth.dto.AuthRequest;
import com.mooi.service.auth.dto.LoginRequestDto;
import com.mooi.service.auth.dto.SignupRequest;
import com.mooi.service.auth.dto.UserRequestDto;
import com.mooi.service.auth.model.Users;
import com.mooi.service.auth.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        authService.signup(request);
        return ResponseEntity.ok("User registered");
    }

//    @GetMapping("/me")
//    public ResponseEntity<?> getUserInfo(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
//        }
//
//        String token = authHeader.substring(7);
//        Users user = authService.getUserFromToken(token);
//
//        Map<String, Object> userInfo = new HashMap<>();
//        userInfo.put("email", user.getEmail());
////        userInfo.put("fullName", user.getProfile().getFullName());
//        userInfo.put("phone", user.getProfile().getPhone());
//
//        return ResponseEntity.ok(userInfo);
//    }

}
