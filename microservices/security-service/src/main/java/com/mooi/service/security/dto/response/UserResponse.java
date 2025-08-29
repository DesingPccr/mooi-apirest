package com.mooi.service.security.dto.response;

import com.mooi.service.security.dto.ProfileDto;
import com.mooi.service.security.dto.RoleDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private UUID defaultRole;
    private String defaultRoleName;
    private String userStatus;
    private String createdAt;
    private ProfileDto profile;
    private List<RoleDto> roles;

    public UserResponse(String id, String username, String email, UUID defaultRole, String defaultRoleName, String userStatus, String createdAt, ProfileDto profile, List<RoleDto> roles) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.defaultRole = defaultRole;
        this.defaultRoleName = defaultRoleName;
        this.userStatus = userStatus;
        this.createdAt = createdAt;
        this.profile = profile;
        this.roles = roles;
    }
}
