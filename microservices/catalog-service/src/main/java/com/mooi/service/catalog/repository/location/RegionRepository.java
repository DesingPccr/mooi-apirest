package com.mooi.service.catalog.repository.location;

import com.mooi.service.catalog.model.location.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {

    @Query(
            value = "SELECT * FROM location.regions r WHERE r.country_id = :countryId AND r.status = CAST(:status AS shared.status_enum)",
            nativeQuery = true
    )
    List<Region> findPublicByCountryId(Long countryId, String status);


    @Query(
            value = "SELECT * FROM location.regions r WHERE r.country_id = :countryId",
            nativeQuery = true
    )
    List<Region> findPrivateByCountryId(Long countryId);

    @Query("SELECT r FROM Region r WHERE r.name = :name")
    Optional<Region> findByName(String name);
}
