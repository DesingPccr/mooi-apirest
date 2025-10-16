package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class MenuDishConfigKey implements Serializable {
    @Serial
    private static final long serialVersionUID = -2801738852671255970L;

    private BigInteger id;
    private BigInteger idDishDetail;
    private Boolean enabled;

}
