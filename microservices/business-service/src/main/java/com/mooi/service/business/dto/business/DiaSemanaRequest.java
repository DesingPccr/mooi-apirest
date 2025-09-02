package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DiaSemanaRequest {
    private Integer id;   // 1=Lunes ... 7=Domingo
    private String name;  // Lunes, Martes, ...
}
