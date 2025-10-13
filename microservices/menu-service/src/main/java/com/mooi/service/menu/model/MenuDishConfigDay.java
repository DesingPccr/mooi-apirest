package com.mooi.service.menu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_dish_config_day", schema = "menu")
public class MenuDishConfigDay {
    @Id
    @Column(name = "id_type_config_day")
    private Long idTypeConfigDay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_menu_dish_det")
    private MenuDishDetail menuDishDetalle;

    @Column(name = "ind_active")
    private Boolean active;

    @Column(name = "creation_day")
    private Date creationDay;

    @Column(name = "end_day")
    private Date endDay;

    public MenuDishConfigDay(Long idTypeConfigDay, Boolean active, Date creationDay, MenuDishDetail menuDishDetalle) {
        this.idTypeConfigDay = idTypeConfigDay;
        this.active = active;
        this.creationDay = creationDay;
        this.menuDishDetalle = menuDishDetalle;
    }
}
