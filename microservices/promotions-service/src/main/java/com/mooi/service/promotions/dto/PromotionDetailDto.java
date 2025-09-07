package com.mooi.service.promotions.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@Builder
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDetailDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 5303099974997193959L;

    private Long idPromotions;
    private String promotionsTitle;
    private String promotionsDesc;
    private Long idTypeCustomer;
    private Long idTypeConfigDay;
    private LocalDate startDay;
    private LocalDate endDay;
    private Integer startTime;
    private LocalDate endTime;
    private Long idInterval;
}
