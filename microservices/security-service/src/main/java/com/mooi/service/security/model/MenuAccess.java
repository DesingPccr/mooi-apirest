//package com.mooi.service.security.model;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "menu_access", schema = "ui")
//@IdClass(MenuAccessId.class)
//public class MenuAccess {
//    @Id
//    @Column(name = "menu_id")
//    private Long menuId;
//
//    @Id
//    @Column(name = "role_id")
//    private Long roleId;
//
//    @Id
//    @Column(name = "module_id")
//    private Long moduleId;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "menu_id", nullable = false)
//    private Menu menu;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "role_id", nullable = false)
//    private Role role;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "module_id", nullable = false)
//    private Module module;
//}
