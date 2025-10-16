package com.mooi.service.menu.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DishCatalogIngredientsDto extends DishCatKeyDto{
    @Serial
    private static final long serialVersionUID = 2795021157789947162L;

    public DishCatalogIngredientsDto(Long id, String description, Boolean active){
        super(id,description,active);
    }
}
