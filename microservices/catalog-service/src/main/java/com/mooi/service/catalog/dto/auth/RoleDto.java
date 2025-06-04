package com.mooi.service.catalog.dto.auth;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class RoleDto {
    private Long id;
    private String name;
    private String description;
    private String status;
    private OffsetDateTime createdAt;

    public RoleDto() {}

    public RoleDto(Long id, String name, String description, OffsetDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
    }
}
