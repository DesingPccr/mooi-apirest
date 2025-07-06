package com.mooi.service.security.dto.response;
//
//import java.util.List;
//
//public class MenuItemResponse {
//    private String name;
//    private String link;
//    private String icon;
//    private List<MenuItemResponse> children;
//
//    public MenuItemResponse(String name, String link, String icon, List<MenuItemResponse> children) {
//        this.name = name;
//        this.link = link;
//        this.icon = icon;
//        this.children = children;
//    }
//
//    // Getters y setters (o usa Lombok @Data para simplificar)
//}


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MenuItemResponse {
    private String label;
    private String icon;
    private List<String> routerLink;
    private List<String> permissions;

    public MenuItemResponse(String label, String icon, String link, List<String> permissions) {
        this.label = label;
        this.icon = icon;
        this.routerLink = List.of(link);
        this.permissions = permissions;
    }
}
