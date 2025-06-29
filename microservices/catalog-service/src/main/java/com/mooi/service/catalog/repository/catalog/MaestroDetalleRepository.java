package com.mooi.service.catalog.repository.catalog;

import com.mooi.service.catalog.model.catalog.MaestroDetalle;
import com.mooi.service.catalog.model.location.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MaestroDetalleRepository extends JpaRepository<MaestroDetalle, Long> {
    @Query(
            value = "SELECT md.id, md.maestro_id, md.name, md.description, md.status, md.guid FROM catalog.maestro_det md WHERE md.maestro_id = :maestroId",
            nativeQuery = true
    )
    List<MaestroDetalle> findAllByGuidParent(Long maestroId);

    MaestroDetalle findByGuid(UUID guid);
}
