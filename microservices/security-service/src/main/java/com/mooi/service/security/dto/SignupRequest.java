package com.mooi.service.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
    // Users
    private String username;
    private String email;
    private String password;
    private String role;
    // Profile
    private String fistName;
    private String lastName;
    private String profileImage;
    private String identityDocument;
    private String identityDocumentImage;
    private String foodie;
    private String phone;
    private String country;
    private String countryCode;
    private String dialCode;
    private String region;
    private String city;
    private String address;
}

