package com.mooi.service.menu.repository;

import com.mooi.service.menu.dto.*;
import com.mooi.service.menu.model.MenuDish;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<MenuDish, Long> {

    @Query(value = """
                    SELECT
                        MNDSH.id_menu_dish as idMenuDish,
                        MNDSH.id_brach As idBranch,
                        MNDSH.id_status As idStatus,
                        MNDSHST.desc_status As status,
                        MNDDSHDT.id_menu_dish_det As idMenuDishDetail,
                        MNDDSHDT.title_menu_dish As titleMenuDish,
                        MNDDSHDT.desc_menu_dish As descMenuDish,
                        MNDDSHDT.ind_schedule As indSchedule,
                        MNDDSHDT.schedule_date As scheduleDate,
                        MNDDSHDT.price As price,
                        MNDDSHDT.start_time As startTime,
                        MNDDSHDT.end_time As endTime,
                        MNDDSHDT.preparation_time As preparationTime,
                        MNDDSHDT.number_people as numberPeople,
                        MNDDSHDT.calories As calories
                    FROM menu.menu_dish MNDSH
                        INNER JOIN menu.menu_dish_detail MNDDSHDT
                            ON MNDSH.ID_MENU_DISH = MNDDSHDT.ID_MENU_DISH
                        INNER JOIN promotions.promotions_status MNDSHST
                            ON MNDSH.ID_STATUS = MNDSHST.ID_STATUS
                    WHERE MNDSH.id_brach = :idBranchMenu
                    AND MNDSH.end_day is null
    """, nativeQuery = true)
    List<MenuDishDto> getMenuDishAll(@Param("idBranchMenu") BigInteger idBranchMenu);


    @Query(value = """
                SELECT
                    MNDSHTR.id_tr_type_cat As idTrTypeCat,
                    MNDSHTR.id_menu_dish_det As idMenuDishDetail,
                    MNDSHTR.id_type_categories As idTypeCategories,
                    MNDTC.desc_type_categories As descTypeCategories,
                    MNDSHTR.id_type_categories_det As idTypeCategoriesDet,
                    MNDCTDT.desc_type_categories_det As descTypeCategoriesDet,
                    MNDSHTR.id_type_ingredients As idTypeIngredients,
                    MNDI.desc_type_ingredients as descTypeIngredients,
                    MNDSHTR.ind_active As indActive
                FROM menu.menu_dish_tr_type_cat MNDSHTR
                     INNER JOIN menu.menu_dish_type_categories MNDTC
                        ON MNDSHTR.id_type_categories = MNDTC.id_type_categories
                    INNER JOIN menu.menu_dish_type_ingredients MNDI
                        ON MNDSHTR.id_type_ingredients = MNDI.id_type_ingredients
                    INNER JOIN menu.menu_dish_type_categories_det MNDCTDT
                        ON MNDSHTR.id_type_categories_det = MNDCTDT.id_type_categories_det
                WHERE MNDSHTR.id_menu_dish_det = :idMenuDashDet
                    AND MNDSHTR.ind_active = true
    """, nativeQuery = true)
    List<MenuDishTrDto> getConfigMenuDish(@Param("idMenuDashDet") BigInteger idMenuDashDet);

    @Query(value = """
                SELECT
                          MNDCT.id_type_categories,
                          MNDCT.desc_type_categories,
                          MNDCT.ind_active
                      FROM menu.menu_dish_type_categories MNDCT
                      WHERE MNDCT.ind_active = true
                    
    """, nativeQuery = true)
    List<DishCatalogCategoriesDto> getDishCatalogCategories();

    @Query(value = """
            SELECT
                MNDCDT.id_type_categories_det,
                MNDCDT.desc_type_categories_det,
                MNDCDT.ind_active
            FROM menu.menu_dish_type_categories_det MNDCDT
            WHERE MNDCDT.ind_active = true
    """, nativeQuery = true)
    List<DishCatalogCategoriesDetDto> getDishCatalogCategoriesDet();

    @Query(value = """
            SELECT
                MCDIGN.id_type_ingredients,
                MCDIGN.desc_type_ingredients,
                MCDIGN.ind_active
            FROM menu.menu_dish_type_ingredients MCDIGN
            WHERE MCDIGN.ind_active = true
    """, nativeQuery = true)
    List<DishCatalogIngredientsDto> getDishCatalogIngredients();

    @Modifying
    @Query(value = """
            UPDATE menu.menu_dish
            SET end_day = CURRENT_TIMESTAMP
            WHERE id_menu_dish = :idMenuDash
    """, nativeQuery = true)
    int deleteMenuDish(@Param("idMenuDash") BigInteger idMenuDash);

    @Modifying
    @Query(value = """
            UPDATE menu.menu_dish
            SET id_status = :idStatus
            WHERE id_menu_dish = :idMenuDash
    """, nativeQuery = true)
    int updateMenuDish(@Param("idMenuDash") BigInteger idMenuDash, @Param("idStatus") BigInteger idStatus);

    @Query(value = """
           SELECT
               id_type_config_day As id,
               desc_config_day AS description,
               ind_active As active
           FROM promotions.promotions_config_day
           ORDER BY id_type_config_day
    """, nativeQuery = true)
    List<DishCatalogConfigDayDto> getConfigDayAll();
}
