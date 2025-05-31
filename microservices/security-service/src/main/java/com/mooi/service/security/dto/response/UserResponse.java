package com.mooi.service.security.dto.response;

import com.mooi.service.security.dto.ProfileDto;
import com.mooi.service.security.dto.RolesDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private String defaultRole;
    private String userStatus;
    private String createdAt;
    private ProfileDto profile;
    private List<RolesDto> roles;

    public UserResponse(String id, String username, String email, String defaultRole, String userStatus, String createdAt, ProfileDto profile, List<RolesDto> roles) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.defaultRole = defaultRole;
        this.userStatus = userStatus;
        this.createdAt = createdAt;
        this.profile = profile;
        this.roles = roles;
    }
}
