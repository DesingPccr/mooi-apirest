package com.mooi.service.promotions.repository;

import com.mooi.service.promotions.dto.*;
import com.mooi.service.promotions.model.Promotions;
import com.mooi.service.promotions.request.PromotionsUpdateRequest;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Repository
public interface PromotionsRepository extends JpaRepository<Promotions, BigInteger> {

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
        """,
            nativeQuery = true)
    List<PromotionsBrachesDto> buscarIdBranch(@Param("idBusinessUui") UUID idBusinessUui);

    @Query(value = """
            SELECT
                 id_type_config_day as idTypeConfigDay,
                 desc_config_day as descDay,
                 ind_active as status
            FROM promotions.promotions_config_day
            WHERE ind_active = true 
        """, nativeQuery = true)
    List<PromotionsDayConfigDto> buscarIdConfigDay();


    @Query(value = """
            SELECT
                    MPT.id_promotions As idPromotions,
                    MPT.id_status As idStatus,
                    PST.desc_status As descStatus,
                    MPTD.promotions_title As title,
                    MPTD.promotions_desc As description,
                    MPTD.id_type_customer As idTypeCustomer,
                    PTY.desc_customer As descTypeCustomer,
                    MPTD.start_day As startDay,
                    MPTD.end_day As endDay,
                    MPTD.start_time As startTime,
                    MPTD.end_time As endTime,
                    MPT.ind_active As indActive,
                    MPT.ind_repeat_monthly As indRepeatMonthly
            FROM PROMOTIONS.promotions MPT
                INNER JOIN PROMOTIONS.promotions_detalle MPTD
                    ON MPT.id_promotions =  MPTD.id_promotions
                INNER JOIN PROMOTIONS.promotions_type_customer PTY
                ON PTY.id_type_customer = MPTD.id_type_customer
                INNER JOIN PROMOTIONS.promotions_status PST
                    ON PST.id_status =  MPT.id_status
            WHERE MPT.id_business = :idBusiness
                AND MPT.IND_ACTIVE = true
        """, nativeQuery = true)
    List<PromotionConfigDto> buscarIdPromotionConfig(@Param("idBusiness") BigInteger idBusiness);


    @Query(value = """
                SELECT
                    PCFN.id_type_config_day As idConfigDay,
                    MPCDB.id_promotions As idPromotions,
                    MPCDB.ind_active As active,
                    PCFN.desc_config_day As descDay
                FROM  PROMOTIONS.promotions_config_day_business MPCDB
                    INNER JOIN PROMOTIONS.promotions_config_day PCFN
                    ON PCFN.id_type_config_day = MPCDB.id_type_config_day
                WHERE MPCDB.id_promotions = :idPromotion
                  AND MPCDB.ind_active = true
                  AND MPCDB.end_day is null
    """,nativeQuery = true)
    List<PromotionConfigDayDto> selectIdPromotionConfigDay(@Param("idPromotion") Integer idPromotion);


    @Query(value = """
                SELECT
                    PCNFG.id_promotions_branch As idBranch,
                    PCNFG.ind_active As indActive,
                    PCNFG.id_promotions As idPromotions
                FROM promotions.promotions_branch PCNFG
                WHERE PCNFG.id_promotions = :idPromotion
                AND PCNFG.ind_active = true
    """, nativeQuery = true)
    List<PromotionsBranchDto> selectIdPromotionsBranch(@Param("idPromotion") BigInteger idPromotion);

    @Modifying
    @Query(value ="""
        UPDATE PROMOTIONS.promotions 
                SET ind_active = false 
        WHERE id_promotions = :idPromotions
        """, nativeQuery = true)
    int deleteByIdPromotions(@Param("idPromotions") BigInteger idPromotions);

    @Modifying
    @Query(value=""" 
        UPDATE PROMOTIONS.promotions
        SET ind_repeat_monthly = :indRepeatMonthly,
            modification_date = CURRENT_TIMESTAMP
        WHERE id_promotions = :idPromotions
        """, nativeQuery = true)
    int updatePromotion(@Param("indRepeatMonthly") Boolean indRepeatMonthly,@Param("idPromotions") BigInteger idPromotions);


    @Modifying
    @Query(value = """
        UPDATE PROMOTIONS.promotions_detalle 
        SET promotions_title = :#{#promotions.promotionsTitle},
            promotions_desc = :#{#promotions.promotionsDesc},
            start_day = :#{#promotions.startDay},
            end_day = :#{#promotions.endDay},
            end_time = :#{#promotions.endTimeConvert},
            start_time = :#{#promotions.startTimeConvert}
        WHERE id_promotions = :#{#promotions.idPromotions}
        """, nativeQuery = true)
   int updatePromotionDetalle(@Param("promotions") PromotionsUpdateRequest promotions);

    @Modifying
    @Query(value = """
            UPDATE promotions.promotions_branch
            SET ind_active = false,
                end_day = CURRENT_TIMESTAMP
            WHERE id_promotions = :idPromotions
        """, nativeQuery = true)
    int deletePromotionsBranch(@Param("idPromotions") BigInteger idPromotions);

    @Modifying
    @Query(value = """
            INSERT INTO promotions.promotions_branch
            (id_promotions_branch, ind_active, id_promotions,creation_date)
            VALUES (:#{#promotionsBranch.idBranch}, true, :#{#promotionsBranch.idPromotions}, CURRENT_TIMESTAMP)
        """, nativeQuery = true)
    int insertPromotionsBranch(@Param("promotionsBranch") PromotionsBranchDto promotionsBranchDto);


    @Query(value = """
                SELECT
                    RWBN.id_promotions_branch As idBranch,
                    RWBN.ind_active As active,
                    RWBN.id_promotions As idPromotions
                FROM promotions.promotions_branch RWBN
                WHERE RWBN.id_promotions = :idPromotions
                AND RWBN.end_day is null
                AND RWBN.ind_active = true
        """, nativeQuery = true)
    List<PromotionsBranchDto> selectPromotionsBranch(@Param("idPromotions") BigInteger idPromotions);

    @Modifying
    @Query(value = """
            UPDATE promotions.promotions_config_day_business
                SET end_day = CURRENT_TIMESTAMP,
                    ind_active = false
            WHERE id_promotions = :idPromotion
              AND ind_active = true
              AND end_day is null;
    """, nativeQuery = true)
    int deletePromotionsConfigDayDto(@Param("idPromotion") BigInteger idPromotion);


    @Modifying
    @Query(value = """
            INSERT INTO promotions.promotions_config_day_business (id_type_config_day, id_promotions, creation_date, ind_active)
                VALUES(:#{#configDayDto.idTypeConfigDay}, :idPromotion, CURRENT_TIMESTAMP, true);
    """, nativeQuery = true)
    int insertPromotionsConfigDayDto(@Param("configDayDto") PromotionsDayConfigDto configDayDto, @Param("idPromotion") BigInteger idPromotion);
}
