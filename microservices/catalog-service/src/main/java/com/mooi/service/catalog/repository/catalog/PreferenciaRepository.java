package com.mooi.service.catalog.repository.catalog;

import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.dto.catalog.PreferenciaFlatDto;
import com.mooi.service.catalog.model.catalog.Preferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PreferenciaRepository extends JpaRepository<Preferencia, Long> {


        @Query("""
        SELECT new com.mooi.service.catalog.dto.catalog.PreferenciaFlatDto(
           p.id,  p.question, p.profileStatus, p.multipleSelection, p.guid, md.id, md.maestroId, md.guid, md.name, md.description, md.status
        )
        FROM Preferencia p
        JOIN MaestroDetalle md ON p.maestro.id = md.maestroId
        WHERE p.profileStatus = :profileStatus
          AND p.status = 'ACTIVE'
          AND md.status = 'ACTIVE'
        ORDER BY p.id, md.id
    """)
        List<PreferenciaFlatDto> findPreferenciasConItems(String profileStatus);


    @Query("SELECT new com.mooi.service.catalog.dto.catalog.PreferenciaDto(p.id, m.id, m.name, p.maestro, p.question, p.profileStatus, p.multipleSelection, p.status, p.guid, null ) FROM Preferencia p JOIN p.maestro m")
    List<PreferenciaDto> findAllPrivate();

    Preferencia findByGuid(UUID guid);
}
