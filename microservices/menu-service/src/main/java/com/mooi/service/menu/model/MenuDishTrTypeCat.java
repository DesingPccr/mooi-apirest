package com.mooi.service.menu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_dish_tr_type_cat", schema = "menu")
public class MenuDishTrTypeCat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tr_type_cat")
    private Long idTrTypeCat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_categories_det", nullable = false)
    private MenuDishTypeCategoriesDet typeCategoriesDet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_categories", nullable = false)
    private MenuDishTypeCategories typeCategories;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_menu_dish_det", nullable = false)
    private MenuDishDetail menuDishDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_ingredients", nullable = false)
    private MenuDishTypeIngredients typeIngredients;

    @Column(name = "ind_active", nullable = false)
    private Boolean active;

    @Column(name = "creation_day", nullable = false)
    private Date creationDay;

    @Column(name = "end_day")
    private Date endDay;

    /**
     *
     * @param typeCategoriesDet
     * @param typeCategories
     * @param menuDishDetalle
     * @param typeIngredients
     * @param active
     * @param creationDay
     */
    public MenuDishTrTypeCat(MenuDishTypeCategoriesDet typeCategoriesDet,MenuDishTypeCategories typeCategories,MenuDishDetail menuDishDetalle,
                             MenuDishTypeIngredients typeIngredients,Boolean active,Date creationDay){
        this.typeCategoriesDet = typeCategoriesDet;
        this.typeCategories = typeCategories;
        this.menuDishDetalle = menuDishDetalle;
        this.typeIngredients = typeIngredients;
        this.active = active;
        this.creationDay = creationDay;
    }
}
