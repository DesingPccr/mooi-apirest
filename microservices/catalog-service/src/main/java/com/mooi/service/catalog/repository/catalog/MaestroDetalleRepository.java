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
            value = "SELECT md.* FROM catalog.maestro_det md WHERE md.maestro_id = :maestroId",
            nativeQuery = true
    )
    List<MaestroDetalle> findAllByMaestroId(Long maestroId);

    MaestroDetalle findByGuid(UUID guid);

    List<MaestroDetalle> findAllByParentId(Long parentId);

    @Query(
            value = "SELECT md.* FROM catalog.maestro_det md WHERE md.maestro_id = :maestroId AND md.status = 'ACTIVE'",
            nativeQuery = true
    )
    List<MaestroDetalle> findPublicAllByMaestroId(Long maestroId);
}
