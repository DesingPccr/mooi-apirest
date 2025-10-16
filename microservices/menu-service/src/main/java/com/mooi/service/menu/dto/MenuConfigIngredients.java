package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MenuConfigIngredients extends MenuDishConfigKey implements Serializable {
    @Serial
    private static final long serialVersionUID = 1967474780021364298L;

    private BigInteger idCategory;
    private String descriptionCategories;

    private BigInteger idCategoryDetail;
    private String descriptionCategoryDetail;

    private List<MenuDishIngredientsDto> dishIngredients;

    public MenuConfigIngredients(BigInteger id, BigInteger idDishDetail, Boolean enabled, BigInteger idCategory, String descriptionCategories, BigInteger idCategoryDetail,
            String descriptionCategoryDetail, List<MenuDishIngredientsDto> dishIngredients) {
        super(id,idDishDetail,enabled);
        this.idCategory = idCategory;
        this.descriptionCategories = descriptionCategories;
        this.idCategoryDetail = idCategoryDetail;
        this.descriptionCategoryDetail = descriptionCategoryDetail;
        this.dishIngredients = dishIngredients;
    }

}
