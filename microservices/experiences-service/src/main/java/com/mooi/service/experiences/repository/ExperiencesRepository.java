package com.mooi.service.experiences.repository;

import com.mooi.service.experiences.dto.*;
import com.mooi.service.experiences.model.Experience;
import com.mooi.service.experiences.model.ExperienceConfigDay;
import com.mooi.service.experiences.request.ExperiencesRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ExperiencesRepository extends JpaRepository<Experience, Long> {

    @Query(value = """
                    SELECT
                        CMSTDTL.maestro_id As idMaestro,
                        CMSTDTL.id As idMaestroDatail,
                        CMSTDTL.name As name,
                        CMSTDTL.status As status
                    FROM catalog.maestro cmst
                        INNER JOIN catalog.maestro_det cmstdtl
                            ON cmst.id = cmstdtl.maestro_id
                    WHERE CMST.Name = 'type_file'
                      AND CMSTDTL.Name = 'experiences'
            """, nativeQuery = true)
    List<ExperienceImageDto> selectKeyIdExperience();


   @Modifying
    @Query(value = """
                    UPDATE experience.experience
                    SET 
                        programation_experience =  :#{#experiences.indProgramationExperience},
                        ind_repeat_monthly =  :#{#experiences.indRepeatMounthly},
                        modification_date = CURRENT_TIMESTAMP,
                        id_business = :#{#experiences.idBusiness},
                        ind_accept_terms = :#{#experiences.indAcceptTerms},
                        id_status = :#{#experiences.idStatus}
                    WHERE id_experience = :#{#experiences.id}
    """, nativeQuery = true)
    int updateExperience(@Param("experiences") ExperiencesRequest experiences);


    @Modifying
    @Query(value = """
                UPDATE experience.experience_detail
                SET schedule_date = :#{#experiences.experienceDetailDto.scheduleDate},
                    experience_title = :#{#experiences.experienceDetailDto.title},
                    experience_desc = :#{#experiences.experienceDetailDto.descripcion},
                    id_experience_category = :#{#experiences.experienceDetailDto.idCategory},
                    experie_cost = :#{#experiences.experienceDetailDto.cost},
                    experience_guests_customer = :#{#experiences.experienceDetailDto.guestCustomer},
                    experience_limit_customer = :#{#experiences.experienceDetailDto.limitGuestCustomer},
                    experience_member_number = :#{#experiences.experienceDetailDto.memberGuestCustomer},
                    start_time = :#{#startTime},
                    end_time = :#{#endTime},
                    ind_schedule = :#{#experiences.experienceDetailDto.isProgramation}
                WHERE id_experience = :#{#experiences.id}
    """, nativeQuery = true)
   int updateExperienceDetail(@Param("experiences") ExperiencesRequest experiences,@Param("startTime") LocalTime startTime, @Param("endTime") LocalTime endTime);



   @Modifying
   @Query(value = """
                    UPDATE experience.experience_config_day
                        SET ind_active = false,
                            end_day = CURRENT_TIMESTAMP
                    WHERE id_experience_detail = :idExperience            
   """, nativeQuery = true)
   int updateExperienceConfigDay(@Param("idExperience") BigInteger idExperience);

   @Modifying
   @Query(value = """
        INSERT INTO experience.experience_config_day (id_type_config_day, id_experience_detail, ind_active, creation_day)
        VALUES(:idConfigDay, :idExperienceDetail, true, CURRENT_TIMESTAMP)
    """, nativeQuery = true)
   int insertExperienceConfigDay(@Param("idConfigDay") BigInteger idConfigDay, @Param("idExperienceDetail") BigInteger idExperienceDetail);

   @Modifying
   @Query(value = """
                UPDATE experience.experience
                    SET end_day = CURRENT_TIMESTAMP
                WHERE id_experience = :idExperience 
    """, nativeQuery = true)
   int updateExperience(@Param("idExperience") BigInteger idExperience);


   @Query(value = """
                    SELECT
                        EXPS.id_experience As idExperience,
                        EXPDTL.id_experience_detail As idExperieceDetail,
                        EXPS.id_business As idBusiness,
                        EXPS.ind_repeat_monthly As indRepeatMonth,
                        EXPS.ind_accept_terms As indAceptTerms,
                        EXPS.programation_experience As indProgramationExperience,
                        EXPDTL.ind_schedule As indSchedule,
                        EXPDTL.schedule_date As scheduleDate,
                        EXPDTL.id_experience_category As idCategory,
                        EXPDTL.experience_title As title,
                        EXPDTL.experience_desc As descripcion,
                        EXPDTL.experie_cost As cost,
                        EXPDTL.experience_guests_customer As guestCustomer,
                        EXPDTL.experience_limit_customer As limitGuestCustomer,
                        EXPDTL.experience_member_number As memberGuestCustomer,
                        EXPDTL.start_time As startTime,
                        EXPDTL.end_time As endTime,
                        EXPS.id_status As idStatus
                    FROM experience.experience EXPS
                     INNER JOIN experience.experience_detail EXPDTL
                                ON EXPS.id_experience = EXPDTL.id_experience
                    WHERE EXPS.id_business = :idBusines
                    AND EXPS.end_day is null
   """,nativeQuery = true)
   List<ExperienceAllDto> getExperienceAll(@Param("idBusines") BigInteger idBusines);


   @Query(value = """
                       SELECT
                            EXCDY.id_type_config_day As idConfigDay,
                            EXCDY.id_experience_detail As idExperienceDetail,
                            EXCDY.ind_active As active, 
                            EXCCD.desc_config_day As diaDesc
                        FROM experience.experience_config_day EXCDY
                            INNER JOIN promotions.promotions_config_day EXCCD
                                ON EXCDY.id_type_config_day = EXCCD.id_type_config_day
                        WHERE EXCDY.id_experience_detail = :idExperienceDet
                        AND EXCDY.ind_active = true
    """, nativeQuery = true)
   List<ExperiencesConfigDayDetailDto> getExperienceConfigDay(@Param("idExperienceDet") Long idExperienceDet);

   @Modifying
   @Query(value = """
                UPDATE experience.experience
                    SET id_status = :idStatus
                WHERE id_experience = :idExperience 
    """, nativeQuery = true)
   int updateExperienceInActive(@Param("idStatus") BigInteger idStatus, @Param("idExperience") BigInteger idExperience);


   @Query(value = """
           SELECT
               id_type_config_day As id,
               desc_config_day AS description,
               ind_active As active
           FROM promotions.promotions_config_day
           ORDER BY id_type_config_day
   """, nativeQuery = true)
   List<ConfigDayKeyDto> getCongifDayAll();

  @Query(value = """
                SELECT
                    EXPCT.id_experience_category,
                    EXPCT.desc_category,
                    EXPCT.ind_active
                FROM experience.experience_category EXPCT
                WHERE EXPCT.ind_active = true
    """, nativeQuery = true)
   List<ConfigCategoryKeyDto> getConfigCategoryAll();

  @Query(value = """
          SELECT
            id_experience_branch As idBranch,
            ind_active As indActive,
            id_experience As idExperience
         FROM experience.experience_branch
         WHERE id_experience = :idExp
           AND ind_active = true
    """, nativeQuery = true)
  List<ExperienceBranchDto> getConfigBranches(@Param("idExp") BigInteger idExp);

  @Modifying
  @Query(value = """
                UPDATE experience.experience_branch
                SET ind_active = false,
                    end_day = CURRENT_TIMESTAMP
                WHERE id_experience = :idExperience
    """, nativeQuery = true)
  int deleteConfigBranch(@Param("idExperience") BigInteger idExperience);

  @Modifying
  @Query(value = """
          INSERT INTO experience.experience_branch(id_experience_branch, ind_active, id_experience, creation_date)
          VALUES (:#{#experiencesConfigBranch.idBranch}, true, :#{#experiencesConfigBranch.idExperience}, CURRENT_TIMESTAMP)
  """, nativeQuery = true)
  int insertConfigBranch(@Param("experiencesConfigBranch") ExperienceBranchDto experiencesConfigBranch);
}
