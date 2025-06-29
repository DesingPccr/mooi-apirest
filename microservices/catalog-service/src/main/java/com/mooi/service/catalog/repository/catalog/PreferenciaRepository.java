package com.mooi.service.catalog.repository.catalog;

import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.model.catalog.Preferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PreferenciaRepository extends JpaRepository<Preferencia, Long> {

//    @Query("SELECT PreferenciaDto(p.id, m.id, p.maestro, m.name, p.question, p.profileStatus, p.multipleSelection, p.guid, p.status) FROM Preferencia p JOIN p.maestro m")
//    List<PreferenciaDto> findAllPrivate();

    @Query("SELECT new com.mooi.service.catalog.dto.catalog.PreferenciaDto(p.id, m.id, m.name, p.maestro, p.question, p.profileStatus, p.multipleSelection, p.guid, p.status) FROM Preferencia p JOIN p.maestro m")
    List<PreferenciaDto> findAllPrivate();

    Preferencia findByGuid(UUID guid);
}
