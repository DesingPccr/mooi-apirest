package com.mooi.service.experiences.util.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EnumNivelErrorApi {
    CONTROLADOR(1, "Error creado en el controller"),
    SERVICIO(2, "Error creado en el service"),
    REPOSITORIO(1, "Error creado en el repositorio"),
    DAO(1, "Error creado en el dao");

    private final Integer id;
    private final String descripcion;

}
