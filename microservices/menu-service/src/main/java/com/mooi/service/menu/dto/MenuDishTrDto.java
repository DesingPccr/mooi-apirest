package com.mooi.service.menu.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class MenuDishTrDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 8682531364088467816L;

    private Long idTrTypeCat;
    private Long idMenuDishDetail;
    private Long idTypeCategories;
    private String descTypeCategories;
    private Long idTypeCategoriesDet;
    private String descTypeCategoriesDet;
    private Long idTypeIngredients;
    private String descTypeIngredients;
    private Boolean indActive;


}
