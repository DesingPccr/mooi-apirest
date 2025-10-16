package com.mooi.service.menu.repository;

import com.mooi.service.menu.dto.MenuDishDto;
import com.mooi.service.menu.model.MenuDish;
import org.springframework.data.jpa.repository.JpaRepository;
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

}
