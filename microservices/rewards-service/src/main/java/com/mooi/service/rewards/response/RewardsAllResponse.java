package com.mooi.service.rewards.response;

import com.mooi.service.rewards.dto.RewardsBranchDto;
import com.mooi.service.rewards.dto.RewardsBusinessDto;
import com.mooi.service.rewards.dto.RewardsConfigDayDto;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Date;
import java.util.List;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class RewardsAllResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = -6729739398553550707L;

    private BigInteger idRewards;
    private BigInteger idBusiness;
    private Integer idStatus;
    private String descStatus;
    private BigInteger idRewardsDetail;
    private String titleRewards;
    private String descRewards;
    private Boolean indRewardsSchedule;
    private Date rewardsScheduleDate;
    private Integer rangeDays;
    private BigInteger idTypeRewards;
    private String descTypeRewards;
    private Integer numberRepeatRewards;
    private Integer numberStampsRewards;
    private String policiesRewards;
    private Boolean indTermsConditionRewards;
    private BigInteger idTypeCategories;
    private String descTypeCategories;
    private BigInteger idTypeCategoriesDet;
    private String descTypeCategoriesDet;

    private List<RewardsBranchDto> rewardsBranches;
    private List<RewardsConfigDayDto> rewardsConfigDays;

}
