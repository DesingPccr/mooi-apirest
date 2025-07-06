package com.mooi.service.catalog.dto.auth;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class PermissionWithMenuIdDto {
    private Long id;
    private String name;
    private UUID guid;
    private Long menuId;
    private String menuName;

    public PermissionWithMenuIdDto(Long id, String name, UUID guid, Long menuId, String menuName) {
        this.id = id;
        this.name = name;
        this.guid = guid;
        this.menuId = menuId;
        this.menuName = menuName;
    }

}
