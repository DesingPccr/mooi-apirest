package com.mooi.service.experiences.repository;

import com.mooi.service.experiences.dto.ExperienceImageDto;
import com.mooi.service.experiences.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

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
}
