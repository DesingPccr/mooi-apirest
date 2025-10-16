package com.mooi.service.menu.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class MenuDishTrKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -8054513960837706832L;
    
    private Long idTypeCategories;
    private String descTypeCategories;
}
