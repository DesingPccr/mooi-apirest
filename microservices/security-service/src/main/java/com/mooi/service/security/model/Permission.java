package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "permissions", schema = "auth")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, unique = true, nullable = false)
    private String code;

    @Column(length = 50, nullable = false)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 15, nullable = false)
    private String status = "ACTIVE";

    @Column(nullable = false, columnDefinition = "uuid")
    private UUID guid = UUID.randomUUID();

    @Column(name = "created_at", columnDefinition = "timestamptz")
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at", columnDefinition = "timestamptz")
    private OffsetDateTime updatedAt = OffsetDateTime.now();
}


//package com.mooi.service.security.model;
//
//import com.mooi.shared.enums.StatusEnum;
////import com.mooi.shared.enums.StatusEnumConverter;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.util.HashSet;
//import java.util.Set;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "permissions", schema = "auth")
//public class Permission {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String name;
//
//    // Relación con roles (auth.role_permissions)
//    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
//    private Set<Role> roles = new HashSet<>();
//
//    // Relación con policies (auth.policy_permission)
//    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
//    private Set<Policy> policies = new HashSet<>();
//
//    // Relación con menus (ui.menu_permission)
////    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
////    private Set<Menu> menus = new HashSet<>();
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "status", nullable = false, columnDefinition = "shared.status_enum")
////    @Convert(converter = StatusEnumConverter.class)
//    private StatusEnum status;
//
//    // Optional: equals/hashCode solo por id
//}
//
//
////@Entity
////@Table(name = "permissions", schema = "auth")
////public class Permission {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @Column(name = "id")
////    private Long id;
////
////    @Column(name = "name")
////    private String name;
////
////    @Column(name = "resource")
////    private String resource;
////
////    @Column(name = "action")
////    private String action;
////
////    @ManyToMany(mappedBy = "permissions")
////    private Set<Role> roles;
////
////    @Enumerated(EnumType.STRING)
////    @Convert(converter = StatusEnumConverter.class)
////    @Column(name = "status", columnDefinition = "shared.status_enum")
////    private StatusEnum status;
////}
