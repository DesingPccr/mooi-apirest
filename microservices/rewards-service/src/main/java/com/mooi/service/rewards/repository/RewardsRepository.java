package com.mooi.service.rewards.repository;

import com.mooi.service.rewards.dto.*;
import com.mooi.service.rewards.model.Rewards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;


@Repository
public interface RewardsRepository extends JpaRepository<Rewards, Long> {


    /**
     * Consulta todos los registros de recompensas asociados a un negocio.
     * @param idBusiness identificador del negocio
     * @return lista de recompensas asociadas al negocio
     */
    @Query(value = """
                    SELECT
                        RW.id_rewards As idRewards,
                        RW.id_business AS idBusiness,
                        RW.id_status AS idStatus,
                        PS.desc_status As descStatus,
                        RWDT.id_rewards_detail As idRewardsDetail,
                        RWDT.title_rewards As titleRewards,
                        RWDT.desc_rewards As descRewards,
                        RWDT.ind_rewards_schedule As indRewardsSchedule,
                        RWDT.rewards_schedule_date As rewardsScheduleDate,
                        RWDT.range_days As rangeDays,
                        RWDT.id_type_rewards As idTypeRewards,
                        RWTY.desc_type_rewards As descTypeRewards,
                        RWDT.number_repeat_rewards As numberRepeatRewards,
                        RWDT.number_stamps_rewards as numberStampsRewards,
                        RWDT.policies_rewards As policiesRewards,
                        RWDT.ind_terms_conditions_rewards As indTermsConditionRewards,
                        RWDT.id_type_categories As idTypeCategories,
                        MDTC.desc_type_categories As descTypeCategories,
                        RWDT.id_type_categories_det As idTypeCategoriesDet,
                        MDCTD.desc_type_categories_det AS descTypeCategoriesDet,
                        RWDT.number_discount As numberDiscount,
                        RWDT.free_gift_item As freeGiftItem
                     FROM rewards.rewards RW
                        INNER JOIN rewards.rewards_detail RWDT
                        ON RW.id_rewards = RWDT.id_rewards
                        INNER JOIN rewards.rewards_type RWTY
                        ON RWDT.id_type_rewards = RWTY.id_type_rewards
                        LEFT JOIN menu.menu_dish_type_categories MDTC
                        ON RWDT.id_type_categories = MDTC.id_type_categories
                        LEFT JOIN menu.menu_dish_type_categories_det MDCTD
                        ON RWDT.id_type_categories_det = MDCTD.id_type_categories_det
                        INNER JOIN promotions.promotions_status PS
                        ON RW.id_status = PS.id_status
                    WHERE RW.end_date is null
                    AND RW.id_business = :idBusiness
    """, nativeQuery = true)
    List<RewardsDto> getAllRewards(@Param("idBusiness") BigInteger idBusiness);


    /**
     * Busca un negocio por su id y devuelve una lista de sucursales con sus respectivas sucursales.
     * @param idBusiness identificador del negocio
     * @return lista de sucursales asociadas al negocio con sus respectivas sucursales
     */
    @Query(value = """
            SELECT
                    BS.id as idBusiness,
                    BSB.id as idBusinessBranch,
                    BSB.name as nameBranch,
                    BSB.address as address,
                    BS.status as status
                FROM business.businesses BS
                INNER JOIN business.business_branches BSB ON BS.id = BSB.business_id
                WHERE BS.guid = :idBusinessUui
                AND UPPER(BS.status) = 'ACTIVE'
    """,nativeQuery = true)
    List<RewardsBusinessDto> buscarIdBusiness(@Param("idBusinessUui") UUID idBusinessUui);


    /**
     * Busca las sucursales de un negocio por su id y devuelve una lista de
     * sucursales con sus respectivas sucursales.
     * @param idRewards identificador del negocio
     * @return lista de sucursales asociadas al negocio con sus respectivas sucursales
     */
    @Query(value = """
                SELECT
                    RWBN.id_rewards_branch As idBranch,
                    RWBN.ind_active As active,
                    RWBN.id_rewards As idRewards
                FROM rewards.rewards_branch RWBN
                WHERE RWBN.id_rewards = :idRewards
                AND RWBN.end_day is null
                AND RWBN.ind_active = true
    """, nativeQuery = true)
    List<RewardsBranchDto> buscarIdBusinessBranch(@Param("idRewards") BigInteger idRewards);


    /**
     * Busca las configuraciones de dias de una recompensa por su idRewardsDet y devuelve una lista de configuraciones de dias con sus respectivas activas.
     * @param idRewardsDet identificador de la recompensa
     * @return lista de configuraciones de dias asociadas a la recompensa con sus respectivas activas
     */
    @Query(value = """
                SELECT
                    RWCNF.id_type_config_day As idConfigDay,
                    RWCNF.id_rewards_detail As idRewardsDetail,
                    RWCNF.ind_active As active
                FROM rewards.rewards_config_day RWCNF
                WHERE RWCNF.id_rewards_detail = :idRewardsDet
                  AND RWCNF.end_day is null
                  AND RWCNF.ind_active = true
    """, nativeQuery = true)
    List<RewardsConfigDayDto> buscarIdConfigDay(@Param("idRewardsDet") BigInteger idRewardsDet);

    /**
     * Consulta todas las configuraciones de dias de recompensas asociadas a un negocio.
     * @return lista de configuraciones de dias asociadas al negocio con sus respectivas activas
     */
    @Query(value = """
           SELECT
               id_type_config_day As id,
               desc_config_day AS description,
               ind_active As active
           FROM promotions.promotions_config_day
           ORDER BY id_type_config_day
    """, nativeQuery = true)
    List<RewardsCatalogoConfigDayDto> getConfigDayAll();

    /**
     * Updates the status of a reward to inactive status.
     * @param idRewards the id of the reward to update
     * @param idStatus the id of the status to update the reward to
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            UPDATE rewards.rewards
                SET id_status = :idStatus
            WHERE id_rewards = :idRewards
    """, nativeQuery = true)
    int updateInactiveRewards(@Param("idRewards") BigInteger idRewards, @Param("idStatus") BigInteger idStatus);

    /**
     * Actualiza la fecha de fin de una recompensa seg n su id.
     * @param idRewards identificador de la recompensa
     * @return n mero de filas afectadas
     */
    @Modifying
    @Query(value = """
            UPDATE rewards.rewards
                SET end_date = CURRENT_TIMESTAMP
            WHERE id_rewards = :idRewards
        """, nativeQuery = true)
    int deleteRewards(@Param("idRewards") BigInteger idRewards);

    /**
     * Updates a reward detail with the given information.
     * @param idRewardsDetail the id of the reward detail to update
     * @param titleRewards the new title of the reward
     * @param descRewards the new description of the reward
     * @param indRewardsSchedule whether the reward has a schedule or not
     * @param rewardsScheduleDate the date of the schedule of the reward
     * @param rangeDays the range of days of the reward
     * @param idTypeRewards the id of the type of the reward
     * @param numberRepeatRewards the number of times the reward can be repeated
     * @param numberStampsRewards the number of stamps required for the reward
     * @param policiesRewards the policies of the reward
     * @param indTermsConditionRewards whether the reward has terms and conditions or not
     * @param idTypeCategories the id of the type of categories of the reward
     * @param idTypeCategoriesDet the id of the type of categories detail of the reward
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            UPDATE rewards.rewards_detail
                SET
                    title_rewards = :#{#idRewardsDetail.title},
                    desc_rewards = :#{#idRewardsDetail.descripcion},
                    ind_rewards_schedule = :#{#idRewardsDetail.indSchedule},
                    rewards_schedule_date = :#{#idRewardsDetail.scheduleDate},
                    range_days = :#{#idRewardsDetail.numberDaysRewards},
                    id_type_rewards = :#{#idRewardsDetail.idTypeRewards},
                    number_repeat_rewards = :#{#idRewardsDetail.numberRepeatRewards},
                    number_stamps_rewards = :#{#idRewardsDetail.numberStampsRewards},
                    policies_rewards = :#{#idRewardsDetail.policyRewards},
                    ind_terms_conditions_rewards = :#{#idRewardsDetail.indTermsConditionsRewards},
                    id_type_categories = :#{#idRewardsDetail.typeDishCategoryRewards},
                    id_type_categories_det = :#{#idRewardsDetail.typeDishCategoryDetailRewards},
                    number_discount = :#{#idRewardsDetail.numberDiscount},
                    free_gift_item = :#{#idRewardsDetail.freeGiftItem}
            WHERE id_rewards_detail = :#{#idRewardsDetail.id}
        """, nativeQuery = true)
    int updateRewarsDetail(@Param("idRewardsDetail") RewardsDetailDto idRewardsDetail);

    /**
     * Updates the status of a reward to inactive status.
     * @param idRewards the id of the reward to update
     * @param idStatus the id of the status to update the reward to
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            UPDATE rewards.rewards
                SET id_status = :idStatus,
                    modification_date = CURRENT_TIMESTAMP
            WHERE id_rewards = :idRewards
    """, nativeQuery = true)
    int updateRewards(@Param("idRewards") BigInteger idRewards, @Param("idStatus") BigInteger idStatus);

    /**
     * Sets the active status of a reward config day to false and sets its end date to the current timestamp.
     * @param idRewardsConfigDay the id of the reward config day to update
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            UPDATE rewards.rewards_config_day
                SET ind_active = false,
                    end_day = CURRENT_TIMESTAMP
            WHERE id_rewards_detail = :idRewardsDetail
    """,nativeQuery = true)
    int deleteRewardsConfigDay(@Param("idRewardsDetail") BigInteger idRewardsDetail);


    /**
     * Insert a new record in the rewards_config_day table.
     * @param rewardsConfigDayDto the object containing the data to be inserted
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            INSERT INTO rewards.rewards_config_day (id_type_config_day, id_rewards_detail, ind_active, creation_day)
            VALUES (:#{#rewardsConfig.idConfigDay}, :#{#rewardsConfig.idRewardsDetail}, true ,CURRENT_TIMESTAMP)
    """, nativeQuery = true)
    int insertRewardsConfigDay(@Param("rewardsConfig") RewardsConfigDayDto rewardsConfigDayDto);

    /**
     * Marks a reward as inactive and sets its end date to the current timestamp.
     * @param idRewards the id of the reward to mark as inactive
     * @return the number of affected rows
     */
    @Modifying
    @Query(value="""
            UPDATE rewards.rewards_branch
                SET ind_active = false,
                    end_day = CURRENT_TIMESTAMP
            WHERE id_rewards = :idRewards
        """, nativeQuery = true)
    int deleteRewardsBranch(@Param("idRewards") BigInteger idRewards);

    /**
     * Insert a new record in the rewards_branch table.
     * @param rewardsBranchDto the object containing the data to be inserted
     * @return the number of affected rows
     */
    @Modifying
    @Query(value = """
            INSERT INTO rewards.rewards_branch(id_rewards_branch, ind_active, id_rewards, creation_date)
            VALUES (:#{#rewardsBranch.idBranch}, true, :#{#rewardsBranch.idRewards} ,CURRENT_TIMESTAMP)
    """, nativeQuery = true)
    int insertRewardsBranch(@Param("rewardsBranch") RewardsBranchDto rewardsBranchDto);


    /**
     * Consulta todos los registros de recompensas asociados a un negocio.
     * @param idBusiness identificador del negocio
     * @return lista de recompensas asociadas al negocio
     */
    @Query(value = """
                    SELECT
                        RW.id_rewards As idRewards,
                        RW.id_business AS idBusiness,
                        RW.id_status AS idStatus,
                        PS.desc_status As descStatus,
                        RWDT.id_rewards_detail As idRewardsDetail,
                        RWDT.title_rewards As titleRewards,
                        RWDT.desc_rewards As descRewards,
                        RWDT.ind_rewards_schedule As indRewardsSchedule,
                        RWDT.rewards_schedule_date As rewardsScheduleDate,
                        RWDT.range_days As rangeDays,
                        RWDT.id_type_rewards As idTypeRewards,
                        RWTY.desc_type_rewards As descTypeRewards,
                        RWDT.number_repeat_rewards As numberRepeatRewards,
                        RWDT.number_stamps_rewards as numberStampsRewards,
                        RWDT.policies_rewards As policiesRewards,
                        RWDT.ind_terms_conditions_rewards As indTermsConditionRewards,
                        RWDT.id_type_categories As idTypeCategories,
                        MDTC.desc_type_categories As descTypeCategories,
                        RWDT.id_type_categories_det As idTypeCategoriesDet,
                        MDCTD.desc_type_categories_det AS descTypeCategoriesDet,
                        RWDT.number_discount As numberDiscount,
                        RWDT.free_gift_item As freeGiftItem
                     FROM rewards.rewards RW
                        INNER JOIN rewards.rewards_detail RWDT
                        ON RW.id_rewards = RWDT.id_rewards
                        INNER JOIN rewards.rewards_type RWTY
                        ON RWDT.id_type_rewards = RWTY.id_type_rewards
                        LEFT JOIN menu.menu_dish_type_categories MDTC
                        ON RWDT.id_type_categories = MDTC.id_type_categories
                        LEFT JOIN menu.menu_dish_type_categories_det MDCTD
                        ON RWDT.id_type_categories_det = MDCTD.id_type_categories_det
                        INNER JOIN promotions.promotions_status PS
                        ON RW.id_status = PS.id_status
                    WHERE RW.end_date is null
                    AND RW.id_status = 1
                    AND RW.id_rewards = :idReward
    """, nativeQuery = true)
    List<RewardsDto> getRewardsById(@Param("idReward") BigInteger idReward);
}
