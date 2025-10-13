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
@Table(name = "menu_dish_type_categories", schema = "menu")
public class MenuDishTypeCategories {
    @Id
    @Column(name = "id_type_categories")
    private Long idTypeCategories;

    @Column(name = "desc_type_categories", nullable = false, length = 500)
    private String description;

    @Column(name = "ind_active", nullable = false)
    private Boolean active;

    @Column(name = "creation_date", nullable = false)
    private Date creationDate;

    @Column(name = "modification_date")
    private Date modificationDate;

    @Column(name = "end_day")
    private Date endDay;

    public MenuDishTypeCategories(Long idTypeCategories) {
        this.idTypeCategories = idTypeCategories;
    }
}
