package com.mooi.service.catalog.dto;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RoleDto {
    private Long id;
    private String name;
    private String description;
    private StatusEnum status;

    public RoleDto() {}

    public RoleDto(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}
