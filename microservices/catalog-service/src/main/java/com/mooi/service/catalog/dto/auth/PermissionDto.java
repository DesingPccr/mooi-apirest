package com.mooi.service.catalog.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PermissionDto {
    private Long id;
    private String name;
    private String code;
    private String description;

//    private String resource;
//    private String action;
    private String status;
    private UUID guid;

    public PermissionDto() {}

    public PermissionDto(Long id, String name) {
        this.id = id;
        this.name = name;
//        this.resource = resource;
//        this.action = action;
//        this.status = status;
    }
}
