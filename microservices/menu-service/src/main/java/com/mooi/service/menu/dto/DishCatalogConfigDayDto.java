package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DishCatalogConfigDayDto extends DishCatKeyDto{
    @Serial
    private static final long serialVersionUID = -6694297587745343411L;

    public DishCatalogConfigDayDto(Long id, String description, Boolean active){
        super(id,description,active);
    }
}
