package com.mooi.service.promotions.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name = "promotions_config_day_business")
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsConfigDayBusiness {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_config_day_business")
    private BigInteger idConfigDayBusiness;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_config_day", nullable = false)
    private PromotionsConfigDay promotionsConfigDay;

    @Column(name = "creation_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date creationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_promotions")
    private Promotions promotion;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @Column(name = "end_day")
    private Date endDay;

    public PromotionsConfigDayBusiness(PromotionsConfigDay promotionsConfigDay,
                                       Promotions promotion, Date creationDate, Boolean isActive) {
        this.promotionsConfigDay = promotionsConfigDay;
        this.creationDate = creationDate;
        this.promotion = promotion;
        this.isActive = isActive;
    }
}