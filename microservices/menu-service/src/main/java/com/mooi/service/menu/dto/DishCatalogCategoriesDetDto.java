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
public class DishCatalogCategoriesDetDto extends DishCatKeyDto{
    @Serial
    private static final long serialVersionUID = 7674891221542493828L;

    public DishCatalogCategoriesDetDto(Long id, String description, Boolean active){
        super(id,description,active);
    }
}
