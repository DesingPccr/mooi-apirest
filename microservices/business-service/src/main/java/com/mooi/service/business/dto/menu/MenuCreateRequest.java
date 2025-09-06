package com.mooi.service.business.dto.menu;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MenuCreateRequest {
    @NotNull
    private Long branchId; // sucursal donde se ofrecerá el menú

    @NotNull
    private Long businessId; // redundante pero útil para carpeta de archivos

    @NotBlank
    @Size(max = 50)
    private String nombrePlatillo;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal precio;

    @NotNull
    private Integer categoriaMenuId;

    private String descripcion;

    private Integer tiempoPreparacionMin;

    private Integer cantidadPersonas;

    private Integer cantidadCalorias;

    @NotNull
    private JsonNode ingredientes; // jsonb

    private JsonNode diasDisponibles; // jsonb opcional
}
