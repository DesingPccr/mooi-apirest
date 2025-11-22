package com.mooi.service.menu.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "menu_dish", schema = "menu")
@AllArgsConstructor
@NoArgsConstructor
public class MenuDish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_menu_dish")
    private Long idMenuDish;

    @Column(name = "id_business", nullable = false)
    private Long idBusiness;

    @Column(name = "id_status", nullable = false)
    private Integer idStatus;

    @Column(name = "id_uuid", nullable = false, columnDefinition = "uuid")
    private UUID idUuid;

    @Column(name = "creation_date", nullable = false)
    private Date creationDate;

    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_day")
    private Date endDay;

    @OneToMany(mappedBy = "menuDish", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuDishDetail> menuDishDetalles;

    @OneToMany(mappedBy = "menuDish", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuDishBranch> menuDishBranch;

    /**
     *
     * @param idBusiness
     * @param idStatus
     * @param idUuid
     * @param creationDate
     * @param menuDishDetalles
     */
    public MenuDish(Long idBusiness, Integer idStatus, UUID idUuid, Date creationDate, List<MenuDishDetail> menuDishDetalles) {
        this.idBusiness =  idBusiness;
        this.idStatus = idStatus;
        this.idUuid = idUuid;
        this.creationDate = creationDate;
        this.menuDishDetalles = menuDishDetalles;
    }
}
