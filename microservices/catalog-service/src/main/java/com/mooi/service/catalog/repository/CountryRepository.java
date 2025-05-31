package com.mooi.service.catalog.repository;

import com.mooi.service.catalog.dto.CountryDto;
import com.mooi.service.catalog.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    @Query("SELECT CountryDto(r.id, r.name, r.localeName, r.abbreviation, r.currency, r.currencySymbol, r.phoneCode, r.nationality, r.launchStatus, r.status) FROM Country r")
    List<CountryDto> findAllPrivate();

    @Query(
            value = "SELECT * FROM location.countries r WHERE r.status = CAST(:status AS shared.status_enum)",
            nativeQuery = true
    )
    List<Country> findByStatus(String status);

    @Query("SELECT r FROM Country r WHERE r.name = :name")
    Optional<Country> findByName(String name);
}
