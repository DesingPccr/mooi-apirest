package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@Builder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class MenuDishIngredientsDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 6974908476948780362L;

    private BigInteger id;
    private String desIngredient;
}
