package com.mooi.service.menu.model;

import jakarta.persistence.*;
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
@Table(name = "menu_dish_branch", schema = "menu")
public class MenuDishBranch {

    @Id
    @Column(name = "id_menu_dish_branch")
    private Long idMenuDishBranch;

    @Column(name = "ind_active", nullable = false)
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_menu_dish")
    private MenuDish menuDish;

    @Column(name = "creation_date", nullable = false, updatable = false)
    private Date creationDate;

    @Column(name = "end_day")
    private Date endDay;

    public MenuDishBranch(Long idMenuDishBranch, Boolean isActive, MenuDish menuDish, Date creationDate) {
        this.idMenuDishBranch = idMenuDishBranch;
        this.isActive = isActive;
        this.menuDish = menuDish;
        this.creationDate = creationDate;
    }
}
