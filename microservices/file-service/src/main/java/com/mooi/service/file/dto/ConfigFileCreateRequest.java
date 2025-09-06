package com.mooi.service.file.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfigFileCreateRequest {
    private Long businessesId; // nullable
    private Long usersId; // nullable
    @NotNull
    private Integer typeFileId; // requerido
    private String imageUrl; // opcional; si no viene, el servicio la construye
}
