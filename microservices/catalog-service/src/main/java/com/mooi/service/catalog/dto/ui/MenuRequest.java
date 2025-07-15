package com.mooi.service.catalog.dto.ui;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class MenuRequest {
    private Long id;
    private String name;
    private String description;
    private String link;
    private String icon;
    private Long parentId;
    private Integer menuOrder;
    private String status;
    private UUID guid;
}
