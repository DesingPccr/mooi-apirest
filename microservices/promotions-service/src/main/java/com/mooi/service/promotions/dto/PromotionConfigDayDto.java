package com.mooi.service.promotions.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class PromotionConfigDayDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 5455247669894791715L;

    private Long idConfigDay;
    private Integer idPromotions;
    private Boolean active;
    private String descDay;
}
