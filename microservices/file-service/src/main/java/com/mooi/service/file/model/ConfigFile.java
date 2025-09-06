package com.mooi.service.file.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "config_files", schema = "media")
public class ConfigFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "businesses_id")
    private Long businessesId; // nullable

    @Column(name = "users_id")
    private Long usersId; // nullable

    @Column(name = "type_file_id", nullable = false)
    private Integer typeFileId;

    @Column(name = "image_url", columnDefinition = "text", nullable = false)
    private String imageUrl;

    @Column(name = "status", nullable = false, updatable = false, insertable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;

    @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime updatedAt;
}
