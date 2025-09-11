package com.mooi.service.promotions.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    private Long idConfigDayBusiness;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_config_day", nullable = false,
            referencedColumnName = "id_type_config_day")
    private PromotionsConfigDay promotionsConfigDay;

    @Transient
    private Long idTypeConfigDay;

    @Column(name = "creation_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date creationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_promotions", referencedColumnName = "id_promotions")
    private PromotionsDetalle promotionsDetalle;

    // Agregar campo para el ID de promoción
    @Column(name = "id_promotions", insertable = false, updatable = false)
    private Long idPromotions;

    public PromotionsConfigDayBusiness(Long idTypeConfigDay, PromotionsConfigDay promotionsConfigDay,
                                       Promotions promotion, Date creationDate,
                                       PromotionsDetalle promotionsDetalle) {
        this.idTypeConfigDay = idTypeConfigDay;
        this.promotionsConfigDay = promotionsConfigDay;
        this.creationDate = creationDate;
        this.promotionsDetalle = promotionsDetalle;
    }

    @PrePersist
    private void beforePersist() {
        if (this.promotionsConfigDay != null && this.idTypeConfigDay == null) {
            this.idTypeConfigDay = this.promotionsConfigDay.getIdTypeConfigDay();
        }
    }
}