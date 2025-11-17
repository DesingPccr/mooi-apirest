package com.mooi.service.promotions.model;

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
@Table(name = "promotions_branch", schema = "promotions")
public class PromotionsBranch {

    @Id
    @Column(name = "id_promotions_branch")
    private Long idPromotionsBranch;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_promotions")
    private Promotions promotion;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "end_day")
    private Date endDay;

    public PromotionsBranch(Long idPromotionsBranch, Boolean isActive, Promotions promotion, Date creationDate) {
        this.idPromotionsBranch = idPromotionsBranch;
        this.isActive = isActive;
        this.promotion = promotion;
        this.creationDate = creationDate;
    }
}
