package com.mooi.service.business.model.business;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "business_preferencia", schema = "business")
public class BusinessPreferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    @Column(name = "preferencia_id", nullable = false)
    private Long preferenciaId;

    @Column(name = "respuesta", nullable = false, columnDefinition = "text")
    private String respuesta;

    @Column(name = "status", nullable = false, updatable = false, insertable = false)
    private String status;

    @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private OffsetDateTime updatedAt;
}
