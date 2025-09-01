package com.mooi.service.catalog.repository.catalog;

import com.mooi.service.catalog.model.catalog.MaestroDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MaestroDetalleRepository extends JpaRepository<MaestroDetalle, Long> {
    @Query(
            value = "SELECT md.* FROM catalog.maestro_det md WHERE md.guid = :maestroGuid",
            nativeQuery = true
    )
    List<MaestroDetalle> findAllByGuidParent(UUID maestroGuid);

    MaestroDetalle findByGuid(UUID guid);

    List<MaestroDetalle> findAllByParentId(Long parentId);
}
