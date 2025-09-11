package com.mooi.service.promotions.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Entity
@Table(name = "promotions_config_day")
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsConfigDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_type_config_day",insertable = false, updatable = false)
    private Long idTypeConfigDay;

    @Column(name = "desc_config_day", nullable = false, length = 100)
    private String descConfigDay;

    @Column(name = "ind_active", nullable = false)
    private Boolean indActive;

    @Column(name = "creation_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date creationDate;

    @Column(name = "modification_date", insertable = false, updatable = false)
    @Temporal(TemporalType.DATE)
    private Date modificationDate;

    @Column(name = "end_date",insertable = false, updatable = false)
    @Temporal(TemporalType.DATE)
    private Date endDate;

    public PromotionsConfigDay(Long idTypeConfigDay){
        this.idTypeConfigDay = idTypeConfigDay;
    }
}