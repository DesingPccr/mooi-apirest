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
public class PromotionItemDetailDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -7342135122799457461L;
    private String descDay;
    private String hourStart;
    private String hourEnd;

}
