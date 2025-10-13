package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MenuConfigIngredients implements Serializable {
    @Serial
    private static final long serialVersionUID = 1967474780021364298L;

    private BigInteger id;
    private String description;
    private Boolean enabled;
}
