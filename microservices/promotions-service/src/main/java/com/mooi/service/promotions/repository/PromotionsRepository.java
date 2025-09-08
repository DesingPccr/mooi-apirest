package com.mooi.service.promotions.repository;

import com.mooi.service.promotions.dto.PromotionsBrachesDto;
import com.mooi.service.promotions.dto.PromotionsDayConfigDto;
import com.mooi.service.promotions.model.Promotions;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.SqlResultSetMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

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
            WHERE BS.id = :idBranch
            AND UPPER(BS.status) = 'ACTIVE'
        """,
            nativeQuery = true)
    List<PromotionsBrachesDto> buscarIdBranch(@Param("idBranch") Long idBranch);

    @Query(value = """
            SELECT
                 id_type_config_day as idTypeConfigDay,
                 desc_config_day as descDay,
                 ind_active as status
            FROM promotions.promotions_config_day
            WHERE ind_active = true 
        """,
            nativeQuery = true)
    List<PromotionsDayConfigDto> buscarIdConfigDay();
}
