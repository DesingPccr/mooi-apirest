package com.mooi.service.rewards.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "rewards", schema = "rewards")
public class Rewards {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rewards")
    private Long idRewards;

    @Column(name = "id_status", nullable = false)
    private Integer idStatus;

    @Column(name = "id_uuid", nullable = false, updatable = false, columnDefinition = "UUID")
    private UUID idUuid;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

        @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_date")
    private Date endDate;

    @OneToMany(mappedBy = "rewards", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RewardsBranch> rewardsBranch;

    @OneToMany(mappedBy = "rewards", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RewardsDetail> rewardsDetails;

    @Column(name = "id_business")
    private Long idBusiness;

    public Rewards(Integer idStatus, UUID idUuid, Date creationDate, Long idBusiness) {
        this.idStatus = idStatus;
        this.idUuid = idUuid;
        this.creationDate = creationDate;
        this.idBusiness = idBusiness;
    }

}
