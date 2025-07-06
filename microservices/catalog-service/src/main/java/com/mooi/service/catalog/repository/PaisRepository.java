package com.mooi.service.catalog.repository;


import com.mooi.service.catalog.dto.PaisPublicDto;
import com.mooi.service.catalog.model.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

    @Query("SELECT PaisDto(p.id, p.nombre, p.locale, p.divisa, p.phoneCode) FROM Pais p ORDER BY p.nombre DESC")
    List<PaisPublicDto> findAllForCombo();

    @Query("SELECT p FROM Pais p WHERE p.nombre = :name")
    Optional<Pais> findByName(String name);
}
