package com.mooi.service.experiences.repository;

import com.mooi.service.experiences.dto.ExperienceImageDto;
import com.mooi.service.experiences.model.Experience;
import com.mooi.service.experiences.request.ExperiencesRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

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
                        id_brach = :#{#experiences.idBranch},
                        ind_accept_terms = :#{#experiences.indAcceptTerms}   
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
}
