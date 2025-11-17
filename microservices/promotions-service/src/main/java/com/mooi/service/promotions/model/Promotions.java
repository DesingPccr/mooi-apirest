package com.mooi.service.promotions.model;

import com.mooi.service.promotions.util.DateHelper;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "promotions", schema = "promotions")
public class Promotions implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promotions", nullable = false, updatable = false, columnDefinition = "BIGINT", unique = true)
    private BigInteger idPromotions;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "id_status", nullable = false)
    private BigInteger indStatus;

    @Column(name = "guid", nullable = false, updatable = false, unique = true)
    private UUID guid;

    @Column(name = "id_images", nullable = false)
    private BigInteger idImages;

    @OneToOne(mappedBy = "promotion", cascade = CascadeType.ALL, fetch = FetchType.LAZY, optional = false)
    private PromotionsDetalle detalle;

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PromotionsConfigDayBusiness> configDayBusinesses = new ArrayList<>();

    @Column(name = "ind_repeat_monthly", nullable = true)
    private Boolean indRepeatMonthly;

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PromotionsBranch> promotionsBranch;

    @Column(name = "id_business")
    private Long idBusiness;

    public Promotions(BigInteger idImages, BigInteger indStatus, UUID guid, List<PromotionsConfigDayBusiness> configDayBusinesses,
                      Boolean indRepeatMonthly, Long idBusiness) {
        this.idImages = idImages;
        this.indStatus = indStatus;
        this.guid = guid;
        this.creationDate = DateHelper.crearDate();
        this.configDayBusinesses = configDayBusinesses;
        this.indRepeatMonthly = indRepeatMonthly;
        this.idBusiness = idBusiness;
    }

    public void setConfigDayBusinesses(List<PromotionsConfigDayBusiness> configDayBusinesses) {
        this.configDayBusinesses.clear();
        if (configDayBusinesses != null) {
            this.configDayBusinesses.addAll(configDayBusinesses);
            configDayBusinesses.forEach(c -> c.setPromotion(this));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Promotions that = (Promotions) o;
        return idPromotions != null && idPromotions.equals(that.idPromotions);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
