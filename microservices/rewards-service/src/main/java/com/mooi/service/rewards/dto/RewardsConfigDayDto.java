package com.mooi.service.rewards.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class RewardsConfigDayDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 7555898452165878004L;

    private BigInteger idConfigDay;
    private BigInteger idRewardsDetail;
    private Boolean active;
}
