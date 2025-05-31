package com.mooi.service.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RolesDto {
    private Long id;
    private String name;
    private String description;
    private boolean isDefault;
}
