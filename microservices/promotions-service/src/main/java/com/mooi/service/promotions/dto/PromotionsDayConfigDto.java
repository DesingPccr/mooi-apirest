package com.mooi.service.promotions.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsDayConfigDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -3625894632478026895L;

    private Long idTypeConfigDay;
    private String descDay;
    private boolean status;

}
