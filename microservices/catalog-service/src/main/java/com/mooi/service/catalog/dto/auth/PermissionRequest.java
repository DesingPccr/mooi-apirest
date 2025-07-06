package com.mooi.service.catalog.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PermissionRequest {
    private UUID menuGuid;
    private UUID roleGuid;
    private String permission;
}
