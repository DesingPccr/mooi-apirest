package com.mooi.service.security.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MenuGroupResponse {
    private String label;
    private String icon;
    private List<String> permissions;
    private List<MenuItemResponse> items;

    public MenuGroupResponse(String label, String icon, List<String> permissions, List<MenuItemResponse> items) {
        this.label = label;
        this.icon = icon;
        this.permissions = permissions;
        this.items = items;
    }
}