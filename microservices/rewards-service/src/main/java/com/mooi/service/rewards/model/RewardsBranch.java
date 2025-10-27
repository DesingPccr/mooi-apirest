package com.mooi.service.rewards.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "rewards_branch", schema = "rewards")
public class RewardsBranch {

    @Id
    @Column(name = "id_rewards_branch")
    private Long idRewardsBranch;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rewards")
    private Rewards rewards;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "end_day")
    private Date endDay;

    public RewardsBranch(Long idRewardsBranch, Boolean isActive, Rewards rewards, Date creationDate) {
        this.idRewardsBranch = idRewardsBranch;
        this.isActive = isActive;
        this.rewards = rewards;
        this.creationDate = creationDate;
    }

}
