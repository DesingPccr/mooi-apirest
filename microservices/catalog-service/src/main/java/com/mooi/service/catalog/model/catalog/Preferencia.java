package com.mooi.service.catalog.model.catalog;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mooi.service.catalog.model.auth.Permission;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "preferencia", schema = "catalog")
public class Preferencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

//    @Column(name = "maestro_id")
//    private Long maestroId;

    @Column(name = "question")
    private String question;

    @Column(name = "profile_status")
    private String profileStatus;

    @Column(name = "multiple_selection")
    private Boolean multipleSelection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maestro_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Maestro maestro;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;
}
