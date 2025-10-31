package com.mooi.service.rewards.model;

import lombok.*;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "rewards_detail", schema = "rewards")
public class RewardsDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rewards_detail")
    private Long idRewardsDetail;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "id_rewards", nullable = false)
    private Rewards rewards;

    @Column(name = "title_rewards", length = 150, nullable = false)
    private String titleRewards;

    @Column(name = "desc_rewards", nullable = false)
    private String descriptionRewards; // Assuming this is an ID referencing a translation table

    @Column(name = "ind_rewards_schedule", nullable = false)
    private Boolean indRewardsSchedule;

    @Column(name = "rewards_schedule_date")
    private Date rewardsScheduleDate;

    @Column(name = "range_days", nullable = false)
    private Integer rangeDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_rewards", referencedColumnName = "id_type_rewards", nullable = false)
    private RewardsType rewardsType;

    @Column(name = "number_repeat_rewards", nullable = false)
    private Integer numberRepeatRewards;

    @Column(name = "number_stamps_rewards", nullable = false)
    private Integer numberStampsRewards;

    @Column(name = "policies_rewards", length = 500, nullable = false)
    private String policiesRewards;

    @Column(name = "ind_terms_conditions_rewards", nullable = false)
    private Boolean termsConditionsRewards;

    @Column(name = "id_type_categories")
    private Long idTypeCategories;

    @Column(name = "id_type_categories_det")
    private Long idTypeCategoriesDet;

    @OneToMany(mappedBy = "rewardsDetail", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RewardsConfigDay> rewardsConfigDays;

    @Column(name = "number_discount")
    private Integer numberDiscount;

    @Column(name = "free_gift_item")
    private String freeGiftItem;

    public RewardsDetail(Rewards rewards, String titleRewards, String descriptionRewards, Boolean indRewardsSchedule, Date rewardsScheduleDate,
                            Integer rangeDays, RewardsType rewardsType, Integer numberRepeatRewards, Integer numberStampsRewards, String policiesRewards,
                                Boolean termsConditionsRewards, Long idTypeCategories, List<RewardsConfigDay> rewardsConfigDays, Long idTypeCategoriesDet,
                                    Integer numberDiscount, String freeGiftItem) {
        this.rewards = rewards;
        this.titleRewards = titleRewards;
        this.descriptionRewards = descriptionRewards;
        this.indRewardsSchedule = indRewardsSchedule;
        this.rewardsScheduleDate = rewardsScheduleDate;
        this.rangeDays = rangeDays;
        this.rewardsType = rewardsType;
        this.numberRepeatRewards = numberRepeatRewards;
        this.numberStampsRewards = numberStampsRewards;
        this.policiesRewards = policiesRewards;
        this.termsConditionsRewards = termsConditionsRewards;
        this.idTypeCategories = idTypeCategories;
        this.rewardsConfigDays = rewardsConfigDays;
        this.idTypeCategoriesDet = idTypeCategoriesDet;
        this.numberDiscount = numberDiscount;
        this.freeGiftItem = freeGiftItem;
    }
}
