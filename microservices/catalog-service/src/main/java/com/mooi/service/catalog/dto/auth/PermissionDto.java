package com.mooi.service.catalog.dto.auth;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PermissionDto {
    private Long id;
    private String name;
    private String resource;
    private String action;
    private StatusEnum status;

    public PermissionDto() {}

    public PermissionDto(Long id, String name, String resource, String action) {
        this.id = id;
        this.name = name;
        this.resource = resource;
        this.action = action;
//        this.status = status;
    }
}
