//package com.mooi.service.security.model;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//public class MenuAccessId implements Serializable {
//    private Long menuId;
//    private Long roleId;
//    private Long moduleId;
//
//    public MenuAccessId() {}
//
//    public MenuAccessId(Long menuId, Long roleId, Long moduleId) {
//        this.menuId = menuId;
//        this.roleId = roleId;
//        this.moduleId = moduleId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof MenuAccessId that)) return false;
//        return Objects.equals(menuId, that.menuId) &&
//                Objects.equals(roleId, that.roleId) &&
//                Objects.equals(moduleId, that.moduleId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(menuId, roleId, moduleId);
//    }
//}
//
