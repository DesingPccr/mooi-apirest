package com.mooi.service.catalog.dto.auth;

import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class RoleDto {
    private Long id;
    private String name;
    private String description;
    private String status;
    private OffsetDateTime createdAt;
    private UUID guid;
    private Set<Permission> permissions = new HashSet<>();

    public RoleDto() {}

    public RoleDto(Long id, String name, String description, OffsetDateTime createdAt, UUID guid) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.guid = guid;

    }
}
