package com.mooi.service.catalog.repository;


import com.mooi.service.catalog.dto.PaisMobileDto;
import com.mooi.service.catalog.model.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

    @Query("SELECT PaisDto(p.id, p.nombre, p.locale, p.divisa, p.phoneCode) FROM Pais p ORDER BY p.nombre DESC")
    List<PaisMobileDto> findAllForCombo();
}
