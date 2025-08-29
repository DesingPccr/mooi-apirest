package com.mooi.service.catalog.dto.catalog;

import java.util.UUID;

public record PreferenciaFlatDto(
        Long preferenciaId,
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

