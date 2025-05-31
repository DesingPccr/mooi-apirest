package com.mooi.service.security.dto;

import lombok.Builder;

@Builder
public record UserRequestDto(String username,
                             String email,
                             String password,
                             Long roldId,
                             String firstName,
                             String lastName,
                             String profileImage,
                             String identityDocument,
                             String identityDocumentImage,
                             String foodie,
                             String phone,
                             String country,
                             String region,
                             String address) {
    // No additional methods or fields needed) {
}