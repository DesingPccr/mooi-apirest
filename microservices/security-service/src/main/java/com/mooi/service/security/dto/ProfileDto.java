package com.mooi.service.security.dto;

import com.mooi.service.security.model.Profile;

public record ProfileDto(
        Long id,
        String firstName,
        String lastName,
        String avatarUrl
) {
    public ProfileDto(Profile profile) {
        this(
                profile.getId(),
                profile.getFirstName(),
                profile.getLastName(),
                profile.getProfileImage()
        );
    }
}
