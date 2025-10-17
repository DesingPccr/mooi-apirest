package com.mooi.service.menu.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MenuConfigIngredients extends MenuDishConfigKey implements Serializable {
    @Serial
    private static final long serialVersionUID = 1967474780021364298L;

    private BigInteger idCategory;
    private String descriptionCategories;

    private BigInteger idCategoryDetail;
    private String descriptionCategoryDetail;

    private List<MenuDishIngredientsDto> ingredients;

    private List<DishConfigDayDto> configDays;

    public MenuConfigIngredients(BigInteger id, BigInteger idDishDetail, Boolean enabled, BigInteger idCategory, String descriptionCategories, BigInteger idCategoryDetail,
            String descriptionCategoryDetail, List<MenuDishIngredientsDto> ingredients, List<DishConfigDayDto> configDays) {
        super(id,idDishDetail,enabled);
        this.idCategory = idCategory;
        this.descriptionCategories = descriptionCategories;
        this.idCategoryDetail = idCategoryDetail;
        this.descriptionCategoryDetail = descriptionCategoryDetail;
        this.ingredients = ingredients;
        this.configDays = configDays;
    }

}
