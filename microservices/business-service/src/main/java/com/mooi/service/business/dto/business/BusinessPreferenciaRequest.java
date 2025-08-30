package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessPreferenciaRequest {
    private Long businessId;
    private Long preferenciaId;
    private String respuesta;
}
