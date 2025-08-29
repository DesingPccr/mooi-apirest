//package com.mooi.service.catalog.model.auth;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "role_permissions", schema = "auth")
//public class RolePermission {
//    @EmbeddedId
//    private RolePermissionId id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("roleId")
//    private Role role;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("permissionId")
//    private Permission permission;
//
//    public RolePermission() {  }
//
//    public RolePermission(Role role, Permission permission) {
//        this.role = role;
//        this.permission = permission;
//        this.id = new RolePermissionId(role.getId(), permission.getId());
//    }
//}
