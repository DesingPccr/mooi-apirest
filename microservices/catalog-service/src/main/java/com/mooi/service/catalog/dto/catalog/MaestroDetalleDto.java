package com.mooi.service.catalog.dto.catalog;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class MaestroDetalleDto {
    private Long id;
    private Long maestroId;
    private String name;
    private String description;
    private String status;
    private UUID guid;
    private Long parentId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;


    public MaestroDetalleDto() { }

    public MaestroDetalleDto(Long id, Long maestroId, String name, String description, String status) {
        this.id = id;
        this.maestroId = maestroId;
        this.name = name;
        this.description = description;
        this.status = status;
    }


}
