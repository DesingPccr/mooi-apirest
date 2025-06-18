package com.mooi.service.catalog.dto.ui;

import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class MenuDto {
    private Long id;
    private String name;
    private String description;
    private String link;
    private String icon;
    private String resource;
    private Long parentId;
    private Integer menuOrder;
    private String status;
    private UUID guid;
    private Set<Permission> permissions = new HashSet<>();

    public MenuDto() {}

    public MenuDto(Long id, String name, String description, String link, String icon, Long parentId, Integer menuOrder, UUID guid, Set<Permission> permissions) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.link = link;
        this.icon = icon;
        this.parentId = parentId;
        this.menuOrder = menuOrder;

    }
}
