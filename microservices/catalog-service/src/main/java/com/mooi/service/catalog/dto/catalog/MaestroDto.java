package com.mooi.service.catalog.dto.catalog;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class MaestroDto {
    private Long id;
    private String name;
    private Boolean isProfile;
    private String status;
    private UUID guid;

    public MaestroDto() {
        // Default constructor
    }

    public MaestroDto(Long id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

}
