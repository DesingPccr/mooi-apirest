package com.mooi.service.business.model.business;

import com.fasterxml.jackson.databind.JsonNode;
import com.vladmihalcea.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.Type;

@Getter
@Setter
@Entity
@Table(name = "business_menu", schema = "business")
public class BusinessMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    @Column(name = "nombre_platillo", length = 50, nullable = false)
    private String nombrePlatillo;

    @Column(name = "imagen_platillo", columnDefinition = "text", nullable = false)
    private String imagenPlatillo;

    @Column(name = "precio", precision = 8, scale = 2, nullable = false)
    private BigDecimal precio;

    @Column(name = "categoria_menu_id", nullable = false)
    private Integer categoriaMenuId;

    @Column(name = "descripcion", columnDefinition = "text")
    private String descripcion;

    @Column(name = "disponible_desde")
    private LocalDateTime disponibleDesde;

    @Column(name = "disponible_hasta")
    private LocalDateTime disponibleHasta;

    @Column(name = "tiempo_preparacion_min")
    private Integer tiempoPreparacionMin;

    @Column(name = "cantidad_personas")
    private Integer cantidadPersonas;

    @Column(name = "cantidad_calorias")
    private Integer cantidadCalorias;

    // Nota: la columna está mal escrita en la DDL como 'ingradientes'
    @Type(JsonType.class)
    @Column(name = "ingradientes", columnDefinition = "jsonb", nullable = false)
    private JsonNode ingredientes;

    @Column(name = "status", nullable = false, updatable = false, insertable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private OffsetDateTime updatedAt;

    @Type(JsonType.class)
    @Column(name = "dias_disponibles", columnDefinition = "jsonb")
    private JsonNode diasDisponibles;
}
