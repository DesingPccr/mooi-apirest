package com.mooi.service.catalog.model.ui;

import com.mooi.service.catalog.model.auth.Permission;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "menu_permission", schema = "ui")
public class MenuPermission {
    @EmbeddedId
    private MenuPermissionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("menuId")
    private Menu menu;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("permissionId")
    private Permission permission;


    public MenuPermission() { }

    public MenuPermission(Menu menu, Permission permission) {
        this.menu = menu;
        this.permission = permission;
        this.id = new MenuPermissionId(menu.getId(), permission.getId());
    }
}
