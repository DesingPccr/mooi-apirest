package com.mooi.service.business.dto.business;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class NegocioDto {
    private Long id;
    private Long ownerId;
    private String name;
    private String description;
    private String direccion;
    private String telefono;
    private String status;
    private UUID guid;

    public NegocioDto() {
        // Default constructor
    }

    public NegocioDto(Long id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }
}
