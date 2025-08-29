package com.mooi.service.security.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RoleDto {
    private Long id;
    private String name;
    private String description;
    private String status;
    private UUID guid;
    private boolean isDefault;
}
