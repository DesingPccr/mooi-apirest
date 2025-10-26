package com.mooi.service.rewards.model;

import lombok.*;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "rewards_type", schema = "rewards")
public class RewardsType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_type_rewards")
    private Long idTypeRewards;

    @Column(name = "desc_type_rewards", length = 250, nullable = false)
    private String descriptionTypeRewards;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_date")
    private Date endDate;

    private RewardsType(Long idTypeRewards){
        this.idTypeRewards = idTypeRewards;
    }
}
