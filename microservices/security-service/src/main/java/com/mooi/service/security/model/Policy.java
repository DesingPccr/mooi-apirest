package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "policies", schema = "auth")
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "target_resource", nullable = false)
    private String targetResource;

    @Column(name = "condition_expr")
    private String conditionExpr;

    private String effect;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "policy_permission",
            schema = "auth",
            joinColumns = @JoinColumn(name = "policy_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<Permission> permissions = new HashSet<>();
}

//@Entity
//@Table(name = "policies", schema = "auth")
//public class Policy {
//    @Id @GeneratedValue
//    private Long id;
//
//    private String name;
//    private String targetResource;
//    private String conditionExpr;
//    private String effect;
//
//    @ManyToMany
//    @JoinTable(name = "policy_permission",
//            joinColumns = @JoinColumn(name = "policy_id"),
//            inverseJoinColumns = @JoinColumn(name = "permission_id"))
//    private Set<Permission> permissions;
//}
