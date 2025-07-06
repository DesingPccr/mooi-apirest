package com.mooi.service.security.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "notifications", schema = "shared")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notifications {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "notifications_user_id_fkey"))
    private User user; // Entidad User del schema auth

    @Column(length = 50, nullable = false)
    private String type; // Ej: "WELCOME", "ACCOUNT_ACTIVATION", etc.

    @Column(nullable = false, columnDefinition = "TEXT")
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    private String token;

    @Column(name = "token_expiration")
    private LocalDateTime tokenExpiration;

    @Column(name = "is_read")
    private Boolean isRead;

    @Column(name = "is_sent")
    private Boolean isSent;

    @Column(length = 20)
    private String channel; // "EMAIL", "SMS", "PUSH"

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}