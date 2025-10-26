package com.mooi.service.rewards.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "rewards_config_day", schema = "rewards")
public class RewardsConfigDay {

    @Id
    @Column(name = "id_type_config_day", nullable = false)
    private Long idTypeConfigDay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rewards_detail")
    private RewardsDetail rewardsDetail;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @Column(name = "creation_day")
    private Date creationDay;

    @Column(name = "end_day")
    private Date endDay;


    public RewardsConfigDay(Long idTypeConfigDay, RewardsDetail rewardsDetail, Boolean isActive, Date creationDay) {
        this.idTypeConfigDay = idTypeConfigDay;
        this.rewardsDetail = rewardsDetail;
        this.isActive = isActive;
        this.creationDay = creationDay;
    }

}
