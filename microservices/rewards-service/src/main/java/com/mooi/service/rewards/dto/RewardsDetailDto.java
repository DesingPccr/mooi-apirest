package com.mooi.service.rewards.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mooi.service.rewards.util.DateDeserializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class RewardsDetailDto extends RewardsKeyDto {
    @Serial
    private static final long serialVersionUID = 1700044348214106349L;

    private BigInteger idTypeRewards;

    private Boolean indSchedule;

    @JsonDeserialize(using = DateDeserializer.class)
    private Date scheduleDate;

    private BigInteger numberDaysRewards;

    private BigInteger typeDishCategoryRewards;

    private BigInteger typeDishCategoryDetailRewards;

    private BigInteger numberRepeatRewards;

    private BigInteger numberStampsRewards;

    private List<RewardsConfigDayDto> configDaysRewards;

    private String policyRewards;

    private Boolean indTermsConditionsRewards;

    private BigInteger numberDiscount;

    private String freeGiftItem;

}
