package com.mooi.service.promotions.model;

import com.mooi.service.promotions.util.DateHelper;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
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

    @Column(name = "id_branch", nullable = false)
    private BigInteger idBranch;

    @Column(name = "id_status", nullable = false)
    private BigInteger indStatus;

    @Column(name = "guid", nullable = false, updatable = false, unique = true)
    private UUID guid;

    @Column(name = "id_images", nullable = false)
    private BigInteger idImages;

    @OneToOne(mappedBy = "promotion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PromotionsDetalle detalle;

    public Promotions(BigInteger idBranch, BigInteger idImages, BigInteger indStatus, UUID guid) {
        this.idBranch = idBranch;
        this.idImages = idImages;
        this.indStatus = indStatus;
        this.guid = guid;
        this.creationDate = DateHelper.crearDate();
    }
}
