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
public class PromotionsBrachesDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -7886782789848620403L;

    private Long idBusiness;
    private Long idBusinessBranch;
    private String nameBranch;
    private String address;
    private String status;

}
