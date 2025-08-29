//package com.mooi.service.catalog.model.ui;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//public class MenuPermissionId implements Serializable {
//    private Long menuId;
//    private Long permissionId;
//
//    public MenuPermissionId() {}
//
//    public MenuPermissionId(Long menuId, Long permissionId) {
//        this.menuId = menuId;
//        this.permissionId = permissionId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof MenuPermissionId that)) return false;
//        return menuId.equals(that.menuId) && permissionId.equals(that.permissionId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(menuId, permissionId);
//    }
//}
