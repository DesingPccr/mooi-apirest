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
public class DishCatalogCategoriesDto extends DishCatKeyDto{
    @Serial
    private static final long serialVersionUID = 3235128176632039753L;

    public DishCatalogCategoriesDto(Long id, String description, Boolean active){
        super(id,description,active);
    }
}
