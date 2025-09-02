package com.mooi.service.catalog.repository.catalog;

import com.mooi.service.catalog.model.catalog.Maestro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MaestroRepository extends JpaRepository<Maestro, Long> {
    Maestro findByGuid(UUID guid);
    Maestro findByName(String name);
}
