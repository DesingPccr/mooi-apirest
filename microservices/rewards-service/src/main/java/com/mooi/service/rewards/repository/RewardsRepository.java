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
                        MDCTD.desc_type_categories_det AS descTypeCategoriesDet
                     FROM rewards.rewards RW
                        INNER JOIN rewards.rewards_detail RWDT
                        ON RW.id_rewards = RWDT.id_rewards
                        INNER JOIN rewards.rewards_type RWTY
                        ON RWDT.id_type_rewards = RWTY.id_type_rewards
                        INNER JOIN menu.menu_dish_type_categories MDTC
                        ON RWDT.id_type_categories = MDTC.id_type_categories
                        INNER JOIN menu.menu_dish_type_categories_det MDCTD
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
                WHERE BS.id = :idBusiness
                AND UPPER(BS.status) = 'ACTIVE'
    """,nativeQuery = true)
    List<RewardsBusinessDto> buscarIdBusiness(@Param("idBusiness") BigInteger idBusiness);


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
}
