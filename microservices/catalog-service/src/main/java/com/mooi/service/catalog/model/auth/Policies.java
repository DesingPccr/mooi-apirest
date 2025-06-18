package com.mooi.service.catalog.model.auth;

import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "policies", schema = "auth")
public class Policies {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "target_resource")
    private String targetResource;

    @Column(name = "condition_expr")
    private String conditionExpr;

    @Column(name = "effect")
    private String effect;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false)
    private UUID guid;
}
