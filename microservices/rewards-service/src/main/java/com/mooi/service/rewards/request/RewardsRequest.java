package com.mooi.service.rewards.request;

import com.mooi.service.rewards.dto.RewardsBrachDto;
import com.mooi.service.rewards.dto.RewardsDetailDto;
import com.mooi.service.rewards.dto.RewardsKeyDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.math.BigInteger;
import java.util.List;


@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class RewardsRequest extends RewardsKeyDto {
    @Serial
    private static final long serialVersionUID = 278135327726540875L;

    private BigInteger idBusiness;

    private Integer idStatus;

    private List<RewardsBrachDto> rewardsBranch;

    private RewardsDetailDto rewardsDetail;

}
