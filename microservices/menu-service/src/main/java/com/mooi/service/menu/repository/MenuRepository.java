package com.mooi.service.menu.repository;

import com.mooi.service.menu.dto.*;
import com.mooi.service.menu.model.MenuDish;
import com.mooi.service.menu.response.request.MenuRequest;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<MenuDish, Long> {

    /**
     * Retrieves a list of menu dishes with all their details.
     *
     * @param idBusinessMenuDish The id of the business to retrieve the menu dishes for.
     * @return A list of menu dishes with all their details.
     */
    @Query(value = """
                    SELECT
                        MNDSH.id_menu_dish as idMenuDish,
                        MNDSH.id_business As idBusiness,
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
                    WHERE MNDSH.id_business = :idBusinessMenuDish
                    AND MNDSH.end_day is null
    """, nativeQuery = true)
    List<MenuDishDto> getMenuDishAll(@Param("idBusinessMenuDish") BigInteger idBusinessMenuDish);


    /**
     * Retrieves a list of configurations for a given menu dish detail.
     *
     * @param idMenuDashDet The id of the menu dish detail to retrieve the configurations for.
     * @return A list of configurations for the given menu dish detail.
     */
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

    /**
     * Retrieves a list of dish catalog categories.
     *
     * @return A list of dish catalog categories.
     */
    @Query(value = """
                SELECT
                          MNDCT.id_type_categories,
                          MNDCT.desc_type_categories,
                          MNDCT.ind_active
                      FROM menu.menu_dish_type_categories MNDCT
                      WHERE MNDCT.ind_active = true
                    
    """, nativeQuery = true)
    List<DishCatalogCategoriesDto> getDishCatalogCategories();

    /**
     * Retrieves a list of dish catalog categories detail.
     *
     * @return A list of dish catalog categories detail.
     * @throws MenuException If there is an error while retrieving the list.
     */
    @Query(value = """
            SELECT
                MNDCDT.id_type_categories_det,
                MNDCDT.desc_type_categories_det,
                MNDCDT.ind_active
            FROM menu.menu_dish_type_categories_det MNDCDT
            WHERE MNDCDT.ind_active = true
    """, nativeQuery = true)
    List<DishCatalogCategoriesDetDto> getDishCatalogCategoriesDet();

    /**
     * Retrieves a list of dish catalog ingredients.
     *
     * @return A list of dish catalog ingredients.
     */
    @Query(value = """
            SELECT
                MCDIGN.id_type_ingredients,
                MCDIGN.desc_type_ingredients,
                MCDIGN.ind_active
            FROM menu.menu_dish_type_ingredients MCDIGN
            WHERE MCDIGN.ind_active = true
    """, nativeQuery = true)
    List<DishCatalogIngredientsDto> getDishCatalogIngredients();

    /**
     * Deletes a menu dish with the given id.
     *
     * @param idMenuDash The id of the menu dish to delete.
     * @return The number of rows affected by the deletion.
     */
    @Modifying
    @Query(value = """
            UPDATE menu.menu_dish
            SET end_day = CURRENT_TIMESTAMP
            WHERE id_menu_dish = :idMenuDash
    """, nativeQuery = true)
    int deleteMenuDish(@Param("idMenuDash") BigInteger idMenuDash);

    /**
     * Updates a menu dish with the given id and status.
     *
     * @param idMenuDash The id of the menu dish to update.
     * @param idStatus The status to update the menu dish to.
     * @return The number of rows affected by the update.
     */
    @Modifying
    @Query(value = """
            UPDATE menu.menu_dish
            SET id_status = :idStatus
            WHERE id_menu_dish = :idMenuDash
    """, nativeQuery = true)
    int updateMenuDish(@Param("idMenuDash") BigInteger idMenuDash, @Param("idStatus") BigInteger idStatus);

    /**
     * Retrieves a list of dish config days.
     *
     * @return A list of dish config days.
     */
    @Query(value = """
           SELECT
               id_type_config_day As id,
               desc_config_day AS description,
               ind_active As active
           FROM promotions.promotions_config_day
           ORDER BY id_type_config_day
    """, nativeQuery = true)
    List<DishCatalogConfigDayDto> getConfigDayAll();

    /**
     * Retrieves a list of dish config days for a given menu dish detail.
     *
     * @param idDishDetail The id of the menu dish detail to retrieve the config days for.
     * @return A list of dish config days for the given menu dish detail.
     */
    @Query(value = """
            SELECT
                MDCNF.id_type_config_day As idConfigDay,
                PCD.desc_config_day As descConfigDay,
                MDCNF.id_menu_dish_det As idDishDetail,
                MDCNF.ind_active As indActive
            FROM menu.menu_dish_config_day MDCNF
            INNER JOIN promotions.promotions_config_day PCD
                ON MDCNF.id_type_config_day = PCD.id_type_config_day
            WHERE MDCNF.id_menu_dish_det = :idDishDetail
            AND MDCNF.ind_active = true
     """,nativeQuery = true)
    List<DishConfigDayDto> getDishConfigDay(@Param("idDishDetail") BigInteger idDishDetail);


    /**
     * Updates a menu dish config day by setting the end date to the current timestamp and the active flag to false.
     *
     * @param idDishDetail The id of the menu dish detail to update.
     * @return The number of rows affected by the update.
     */
    @Modifying
    @Query(value = """
            UPDATE menu.menu_dish_config_day
                SET end_day = CURRENT_TIMESTAMP,
                    ind_active = false
            WHERE id_menu_dish_det = :idDishDetail
    """,nativeQuery = true)
    int updateDishConfigDay(@Param("idDishDetail") BigInteger idDishDetail);


    /**
     * Updates a menu dish with the given parameters.
     *
     * @param menuRequest The menu request to update.
     * @return The number of rows affected by the update.
     */
    @Modifying
    @Query(value = """
            UPDATE  menu.menu_dish
                SET id_business = :#{#menus.idBusiness},
                    modification_date = CURRENT_TIMESTAMP,
                    id_status = :#{#menus.idStatus}
            WHERE id_menu_dish = :#{#menus.id}
    """, nativeQuery = true)
    int updateDish(@Param("menus") MenuRequest menuRequest);

    /**
     * Updates a menu detail with the given parameters.
     *
     * @param menuDetailDto The menu detail to update.
     * @param startTime The start time of the menu detail.
     * @param endTime The end time of the menu detail.
     * @return The number of rows affected by the update.
     */
    @Modifying
    @Query(value = """
        UPDATE menu.menu_dish_detail
            SET
            title_menu_dish = :#{#menus.menuDetailDto.title},
            desc_menu_dish = :#{#menus.menuDetailDto.descripcion},
            ind_schedule = :#{#menus.menuDetailDto.isProgramation},
            schedule_date = :#{#menus.menuDetailDto.scheduleDate},
            price = :#{#menus.menuDetailDto.price},
            start_time = :#{#startTime},
            end_time = :#{#endTime},
            preparation_time = :#{#menus.menuDetailDto.preparationTime},
            number_people = :#{#menus.menuDetailDto.numberPeople},
            calories = :#{#menus.menuDetailDto.numberCalories}
        WHERE id_menu_dish_det = :#{#menus.menuDetailDto.id}
    """, nativeQuery = true)
    int updateDishDetail(@Param("menus") MenuRequest menuDetailDto, @Param("startTime") LocalTime startTime, @Param("endTime") LocalTime endTime);


    /**
     * Inserts a new menu config day based on the id provided.
     * @param idConfigDay The id of the config day to insert.
     * @param idMenuDetail The id of the menu detail to insert.
     * @return The number of rows affected by the deletion.
     * @throws MenuException If the insertion fails or an exception occurs.
     */
    @Modifying
    @Query(value = """
            INSERT INTO menu.menu_dish_config_day (id_type_config_day, id_menu_dish_det, ind_active, creation_day)
            VALUES(:idConfigDay, :idMenuDetail, true, CURRENT_TIMESTAMP)
    """, nativeQuery = true)
    int insertMenuConfigDay(@Param("idConfigDay") BigInteger idConfigDay, @Param("idMenuDetail") BigInteger idMenuDetail);

    /**
     * Deletes a menu config branch based on the id provided.
     * @param idMenuDish The id of the menu dish to delete.
     * @return The number of rows affected by the deletion.
     * @throws MenuException If the deletion fails or an exception occurs.
     */
    @Modifying
    @Query(value = """
                UPDATE menu.menu_dish_branch
                    SET ind_active = false,
                        end_day = CURRENT_TIMESTAMP
                WHERE id_menu_dish = :idMenuDish
    """, nativeQuery = true)
    int deleteMenuConfigBranch(@Param("idMenuDish") BigInteger idMenuDish);

    @Modifying
    @Query(value = """
                INSERT INTO menu.menu_dish_branch(id_menu_dish_branch, ind_active, id_menu_dish, creation_date)
                VALUES (:#{#menuDishBranchDto.idBranch}, true, :#{#menuDishBranchDto.idMenuDish}, CURRENT_TIMESTAMP)
    """, nativeQuery = true)
    int insertMenuConfigBranch(@Param("menuDishBranchDto") MenuDishBranchDto menuDishBranchDto);

    @Query(value = """
            SELECT
                id_menu_dish_branch As idBranch,
                ind_active As indActive,
                id_menu_dish As idMenuDish
            FROM menu.menu_dish_branch
            WHERE id_menu_dish = :idMenuBranch
              AND ind_active = true
    """, nativeQuery = true)
    List<MenuDishBranchDto> getMenuConfigBranch(@Param("idMenuBranch") BigInteger idMenuBranch);
}
