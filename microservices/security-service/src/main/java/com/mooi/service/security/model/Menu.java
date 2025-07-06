package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "menus", schema = "ui")
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Menu parent;

    @Column(nullable = false)
    private String name;

    private String description;

    private String link;

    private String icon;

    @Column(name = "menu_order")
    private Long order;



    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "menu_permission",
            schema = "ui",
            joinColumns = @JoinColumn(name = "menu_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<Permission> permissions = new HashSet<>();

    @Column(name = "status", nullable = false)
    private String status;
}
//@Entity
//@Table(name = "menus", schema = "ui")
//public class Menu {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "parent_id")
//    private Menu parent;
//
//    @Column(name = "name")
//    private String name;
//
//    @Column(name = "description")
//    private String description;
//
//    @Column(name = "link")
//    private String link;
//
//    @Column(name = "icon")
//    private String icon;
//
//    @Column(name = "menu_order")
//    private Long order;
//
//    @ManyToMany
//    @JoinTable(name = "menu_permission",
//            schema = "ui",
//            joinColumns = @JoinColumn(name = "menu_id"),
//            inverseJoinColumns = @JoinColumn(name = "permission_id"))
//    private Set<Permission> permissions;
//}
