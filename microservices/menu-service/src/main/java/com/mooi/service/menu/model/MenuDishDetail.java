package com.mooi.service.menu.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "menu_dish_detail", schema = "menu")
public class MenuDishDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_menu_dish_det")
    private Long idMenuDishDet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_menu_dish", nullable = false)
    private MenuDish menuDish;

    @Column(name = "title_menu_dish", nullable = false, length = 250)
    private String titleMenuDish;

    @Column(name = "desc_menu_dish", length = 500)
    private String descriptionMenuDish;

    @Column(name = "ind_schedule", nullable = false)
    private Boolean schedule;

    @Column(name = "schedule_date")
    private Date scheduleDate;

    @Column(name = "price", nullable = false)
    private Long price;

    @Column(name = "id_type_dish")
    private Integer typeDish;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "preparation_time")
    private Integer preparationTime;

    @Column(name = "number_people")
    private Integer numberPeople;

    @Column(name = "calories")
    private Integer calories;

    @OneToMany(mappedBy = "menuDishDetalle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuDishConfigDay> configDays;

    @OneToMany(mappedBy = "menuDishDetalle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuDishTrTypeCat> typeCategories;

    /**
     *
     * @param titleMenuDish
     * @param descriptionMenuDish
     * @param schedule
     * @param scheduleDate
     * @param price
     * @param typeDish
     * @param startTime
     * @param endTime
     * @param preparationTime
     * @param numberPeople
     * @param calories
     * @param menuDish
     */
    public MenuDishDetail(String titleMenuDish, String descriptionMenuDish, Boolean schedule, Date scheduleDate, Long price, Integer typeDish,
                          LocalTime startTime, LocalTime endTime, Integer preparationTime, Integer numberPeople, Integer calories, MenuDish menuDish){
        this.titleMenuDish = titleMenuDish;
        this.descriptionMenuDish = descriptionMenuDish;
        this.schedule = schedule;
        this.scheduleDate = scheduleDate;
        this.price = price;
        this.typeDish = typeDish;
        this.startTime = startTime;
        this.endTime = endTime;
        this.preparationTime = preparationTime;
        this.numberPeople = numberPeople;
        this.calories = calories;
        this.menuDish = menuDish;
    }
}
