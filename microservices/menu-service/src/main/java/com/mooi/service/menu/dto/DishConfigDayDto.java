package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class DishConfigDayDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 36088204516919623L;

    private Long idConfigDay;
    private String descConfigDay;
    private Long idDishDetail;
    private Boolean indActive;
}
