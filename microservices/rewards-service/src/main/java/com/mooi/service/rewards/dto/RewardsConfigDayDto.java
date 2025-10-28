package com.mooi.service.rewards.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@Builder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class RewardsConfigDayDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 7555898452165878004L;

    private Long idConfigDay;
    private Long idRewardsDetail;
    private Boolean active;
}
