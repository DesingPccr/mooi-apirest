package com.mooi.service.security.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users", schema = "auth")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(columnDefinition = "jsonb")
    private String attributes;

    @Enumerated(EnumType.STRING)
//    @Convert(converter = StatusEnumConverter.class)
    @Column(name = "status", nullable = false, columnDefinition = "shared.status_enum")
    private StatusEnum status;

    @Column(name = "created_at", nullable = false)
    private String createdAt;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "profile_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Profile profile;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserRole> userRoles = new HashSet<>();

    public Optional<UserRole> getDefaultUserRole() {
        return userRoles.stream()
                .filter(UserRole::isDefault)
                .findFirst();
    }

//    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "user_role",
//            schema = "auth",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "role_id")
//    )
//    private Set<Role> roles = new HashSet<>();
}

//@Entity
//@Table(name = "users", schema = "auth")
//public class User {
//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    @Column(name = "id", updatable = false, nullable = false)
//    private UUID id;
//
//    @Column(name = "username")
//    private String username;
//
//    @Column(name = "email")
//    private String email;
//
//    @Column(name = "password")
//    private String password;
//
//    @Column(columnDefinition = "jsonb")
//    private String attributes;
//
//    @Column(name = "status")
//    private String status;
//
//    @Column(name = "created_at")
//    private String createdAt;
//
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "profile_id", nullable = false)
//    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // para evitar errores de serialización
//    private Profile profile;
//
//    @ManyToMany(fetch = FetchType.EAGER)
//    @JoinTable(name = "user_role",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "role_id"))
//
//    private Set<Role> roles;
//}
