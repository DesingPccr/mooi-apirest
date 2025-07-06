package com.mooi.service.security.dto;

public record RegisterRequestDto(
        String username,
        String email,
        String password,
        String role,
        // Profile
        String fistName,
        String lastName,
        String profileImage,
        String identityDocument,
        String identityDocumentImage,
        String foodie,
        String phone,
        String country,
        String region,
        String address
) {
}
