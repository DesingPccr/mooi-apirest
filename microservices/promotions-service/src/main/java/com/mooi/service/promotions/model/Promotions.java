package com.mooi.service.promotions.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "promotions", schema = "promotions")
public class Promotions implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promotions", nullable = false, updatable = false, columnDefinition = "BIGINT", unique = true)
    private BigInteger idPromotions;

    @Column(name = "ind_active", nullable = false)
    private Boolean indActive = true;

    @Column(name = "creation_date", nullable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date creationDate;

    @Column(name = "modification_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date modificationDate;

    @Column(name = "id_branch", nullable = false)
    private BigInteger idBranch;

    @Column(name = "ind_status", nullable = false)
    private Integer indStatus;

    @Column(name = "guid", nullable = false, updatable = false, unique = true)
    private String guid;

    @Column(name = "id_images", nullable = false)
    private BigInteger idImages;

    @OneToOne(mappedBy = "promotion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PromotionsDetalle detalle;

    public Promotions(BigInteger idBranch, Integer indStatus, BigInteger idImages, Boolean indActive) {
        this.idBranch = idBranch;
        this.indStatus = indStatus;
        this.idImages = idImages;
        this.indActive = indActive;
    }
}
