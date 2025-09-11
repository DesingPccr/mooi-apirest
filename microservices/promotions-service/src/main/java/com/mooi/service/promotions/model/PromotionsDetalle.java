package com.mooi.service.promotions.model;

import com.mooi.service.promotions.util.TimeConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigInteger;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "promotions_detalle", schema = "promotions")
public class PromotionsDetalle implements Serializable {
    
    @Id
    @Column(name = "id_promotions", nullable = false)
    private BigInteger idPromotions;
    
    @MapsId
    @OneToOne
    @JoinColumn(name = "id_promotions", referencedColumnName = "id_promotions", insertable = false, updatable = false)
    private Promotions promotion;
    
    @Column(name = "promotions_title", nullable = false, length = 200)
    private String promotionsTitle;
    
    @Column(name = "promotions_desc", nullable = false, length = 500)
    private String promotionsDesc;
    
    @Column(name = "id_type_customer", nullable = false)
    private BigInteger idTypeCustomer;
    
    @OneToMany(mappedBy = "promotionsDetalle", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<PromotionsConfigDayBusiness> configDayBusinesses = new ArrayList<>();

    @Column(name = "start_day", nullable = false)
    private Date startDay;
    
    @Column(name = "end_day", nullable = false)
    private Date endDay;
    
    @Column(name = "start_time", nullable = false)
    @Convert(converter = TimeConverter.class)
    private LocalTime startTime;
    
    @Column(name = "end_time", nullable = false)
    @Convert(converter = TimeConverter.class)
    private LocalTime endTime;

    public PromotionsDetalle(Promotions promotion,String promotionsTitle,String promotionsDesc,BigInteger idTypeCustomer,
                             List<PromotionsConfigDayBusiness> configDayBusinesses,Date startDay, Date endDay, LocalTime startTime, LocalTime endTime){
        this.promotion = promotion;
        this.promotionsTitle = promotionsTitle;
        this.promotionsDesc = promotionsDesc;
        this.idTypeCustomer = idTypeCustomer;
        this.configDayBusinesses = configDayBusinesses;
        this.startDay = startDay;
        this.endDay = endDay;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
