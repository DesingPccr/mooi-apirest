package com.mooi.service.catalog.dto.catalog;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MaestroDetalleCreateRequest {
    private String name;
    private String description;
    private Long parentId; // Puede venir como 0 desde el front; se normaliza en el mapper
    private UUID maestroId; // GUID del maestro
    private String status;
}
