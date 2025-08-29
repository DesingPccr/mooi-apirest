package com.mooi.service.security.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoleMenuPermissionId  {

    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "menu_id")
    private Long menuId;

    @Column(name = "permission_id")
    private Long permissionId;

}


//
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import java.time.OffsetDateTime;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "role_menu_permission", schema = "auth")
//public class RoleMenuPermission {
//
//    @EmbeddedId
//    private RoleMenuPermissionId id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("roleId")
//    @JoinColumn(name = "role_id")
//    private Role role;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("menuId")
//    @JoinColumn(name = "menu_id")
//    private com.example.ui.model.Menu menu;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("permissionId")
//    @JoinColumn(name = "permission_id")
//    private Permission permission;
//
//    @Column(name = "created_at", columnDefinition = "timestamptz")
//    private OffsetDateTime createdAt = OffsetDateTime.now();
//
//    @Column(name = "updated_at", columnDefinition = "timestamptz")
//    private OffsetDateTime updatedAt = OffsetDateTime.now();
//}
//
//
////
////import jakarta.persistence.Entity;
////import jakarta.persistence.Table;
////import lombok.Getter;
////import lombok.NoArgsConstructor;
////import lombok.Setter;
////
////@Entity
////@Table(name = "user_role", schema = "auth")
////@Getter
////@Setter
////@NoArgsConstructor
////public class RoleMenuPermissionId {
////}
