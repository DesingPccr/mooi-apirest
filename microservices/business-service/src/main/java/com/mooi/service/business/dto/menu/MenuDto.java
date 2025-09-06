package com.mooi.service.business.dto.menu;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class MenuDto {
    private Long id;
    private Long businessId;
    private String nombrePlatillo;
    private String imagenPlatillo;
    private BigDecimal precio;
    private Integer categoriaMenuId;
    private String descripcion;
    private Integer tiempoPreparacionMin;
    private Integer cantidadPersonas;
    private Integer cantidadCalorias;
    private JsonNode ingredientes;
    private JsonNode diasDisponibles;
    private String status;
    private UUID guid;
    private OffsetDateTime createdAt;
}
