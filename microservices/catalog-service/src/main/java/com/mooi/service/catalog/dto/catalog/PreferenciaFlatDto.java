package com.mooi.service.catalog.dto.catalog;

import com.mooi.service.catalog.model.catalog.Maestro;

import java.util.UUID;

public record PreferenciaFlatDto(
        Long preferenciaId,
        //Maestro maestro, // si lo devuelves completo
        String question,
        String profileStatus,
        Boolean multipleSelection,
        UUID preferenciaGuid,

        Long itemId,
        Long maestroId,
        UUID itemGuid,
        String itemNombre,
        String itemDescripcion,
        String status
) {}

