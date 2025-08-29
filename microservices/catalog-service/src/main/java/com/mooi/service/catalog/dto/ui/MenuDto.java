package com.mooi.service.catalog.dto.ui;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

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
    private Long parentId;
    private Integer menuOrder;
    private String status;
    private UUID guid;

    public MenuDto() {}

    public MenuDto(Long id, String name, String description, String link, String icon, Long parentId, Integer menuOrder, UUID guid) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.link = link;
        this.icon = icon;
        this.parentId = parentId;
        this.menuOrder = menuOrder;

    }
}
