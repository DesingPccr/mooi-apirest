package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class DishCatKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -1668050442518396012L;

    private Long id;
    private String description;
    private Boolean active;
}
