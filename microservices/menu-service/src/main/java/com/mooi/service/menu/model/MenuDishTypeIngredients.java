package com.mooi.service.menu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_dish_type_ingredients", schema = "menu")
public class MenuDishTypeIngredients {
    @Id
    @Column(name = "id_type_ingredients")
    private Long idTypeIngredients;

    @Column(name = "desc_type_ingredients", nullable = false, length = 500)
    private String description;

    @Column(name = "ind_active", nullable = false)
    private Boolean active;

    @Column(name = "creation_date", nullable = false)
    private Date creationDate;

    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_day")
    private Date endDay;

    /**
     *
     * @param idTypeIngredients
     */
    public MenuDishTypeIngredients( Long idTypeIngredients){
        this.idTypeIngredients = idTypeIngredients;
    }
}
