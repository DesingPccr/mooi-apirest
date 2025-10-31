package com.mooi.service.rewards.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class RewardsDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3841624329604922305L;

    private Long idRewards;
    private Long idBusiness;
    private Integer idStatus;
    private String descStatus;
    private Long idRewardsDetail;
    private String titleRewards;
    private String descRewards;
    private Boolean indRewardsSchedule;
    private Date rewardsScheduleDate;
    private Integer rangeDays;
    private Long idTypeRewards;
    private String descTypeRewards;
    private Integer numberRepeatRewards;
    private Integer numberStampsRewards;
    private String policiesRewards;
    private Boolean indTermsConditionRewards;
    private Long idTypeCategories;
    private String descTypeCategories;
    private Long idTypeCategoriesDet;
    private String descTypeCategoriesDet;
    private Integer numberDiscount;
    private String freeGiftItem;
}
