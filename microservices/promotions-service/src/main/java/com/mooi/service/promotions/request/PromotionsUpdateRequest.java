package com.mooi.service.promotions.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.time.LocalTime;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PromotionsUpdateRequest extends PromotionsRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -4308813344590668934L;

    private BigInteger idPromotions;

    private LocalTime startTimeConvert;
    private LocalTime endTimeConvert;

}
