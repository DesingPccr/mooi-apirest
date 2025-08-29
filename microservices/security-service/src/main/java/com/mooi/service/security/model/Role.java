package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "roles", schema = "auth")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, unique = true, nullable = false)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 15, nullable = false)
    private String status = "ACTIVE";

    @Column(name = "is_manageable", nullable = false)
    private Boolean isManageable = true;

    @Column(name = "super_admin", nullable = false)
    private Boolean superAdmin = false;

    @Column(nullable = false, columnDefinition = "uuid")
    private UUID guid = UUID.randomUUID();

    @Column(name = "created_at", columnDefinition = "timestamptz")
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at", columnDefinition = "timestamptz")
    private OffsetDateTime updatedAt = OffsetDateTime.now();
}


//
////import com.mooi.shared.enums.StatusEnumConverter;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.util.HashSet;
//import java.util.Set;
//import java.util.UUID;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "roles", schema = "auth")
//public class Role {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false, unique = true)
//    private String name;
//
//    @Column(name = "description")
//    private String description;
//
//    @Column(name = "is_manageable")
//    private Boolean isManageable;
//
//    @Column(name = "super_admin")
//    private Boolean superAdmin;
//
//    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "role_permissions",
//            schema = "auth",
//            joinColumns = @JoinColumn(name = "role_id"),
//            inverseJoinColumns = @JoinColumn(name = "permission_id")
//    )
//    private Set<Permission> permissions = new HashSet<>();
//
////    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
////    private Set<User> users = new HashSet<>();
//
//    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
//    private Set<UserRole> userRoles = new HashSet<>();
//
//    @Column(name = "status", nullable = false)
//    private String status;
//
//    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
//    private UUID guid;
//}
//
//
////@Entity
////@Table(name = "roles", schema = "auth")
////public class Role {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @Column(name = "id")
////    private Long id;
////
////    @Column(name = "name")
////    private String name;
////
////    @Column(name = "description")
////    private String description;
////
////    @ManyToMany(fetch = FetchType.LAZY)
////    @JoinTable(name = "role_permissions",
////            joinColumns = @JoinColumn(name = "role_id"),
////            inverseJoinColumns = @JoinColumn(name = "permission_id"))
////    private Set<Permission> permissions;
////
////    @ManyToMany(fetch = FetchType.LAZY)
////    @JoinTable(name = "user_role",
////            joinColumns = @JoinColumn(name = "role_id"),
////            inverseJoinColumns = @JoinColumn(name = "user_id"))
////    private Set<User> user;
////
////    @Enumerated(EnumType.STRING)
////    @Convert(converter = StatusEnumConverter.class)
////    @Column(name = "status", columnDefinition = "shared.status_enum")
////    private StatusEnum status;
////}
