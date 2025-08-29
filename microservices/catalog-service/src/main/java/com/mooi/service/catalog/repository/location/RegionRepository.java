package com.mooi.service.catalog.repository.location;

import com.mooi.service.catalog.model.location.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {

//    @Query(
//            value = "SELECT * FROM location.regions r WHERE r.country_id = :countryId AND r.status = CAST(:status AS shared.status_enum)",
//            nativeQuery = true
//    )
//    List<Region> findPublicByCountryId(Long countryId, String status);
//
//
//    @Query(
//            value = "SELECT * FROM location.regions r WHERE r.country_id = :countryId",
//            nativeQuery = true
//    )
//    List<Region> findPrivateByCountryId(Long countryId);
//
    @Query("SELECT r FROM Region r WHERE r.name = :name")
    Optional<Region> findByName(String name);

//    @Query("SELECT r FROM Region r INNER JOIN r.country c WHERE c.guid = :countryGuid and r.status = :status"
//    )
@Query(
        value = "SELECT r.* FROM location.regions r INNER JOIN location.countries c ON r.country_id = c.id WHERE c.guid = :countryGuid and r.status = :status",
        nativeQuery = true
)
    List<Region> findByCountryGuidAndStatus(UUID countryGuid, String status);

//    @Query( "SELECT r FROM Region r INNER JOIN Country c ON r.country.id = c.id WHERE c.guid = :countryGuid" )
    @Query(
            value = "SELECT r.* FROM location.regions r INNER JOIN location.countries c ON r.country_id = c.id WHERE c.guid = :countryGuid",
            nativeQuery = true
    )
    List<Region> findByCountryGuid(UUID countryGuid);

    @Query("SELECT r FROM Region r WHERE r.guid = :uuid")
    Optional<Region> findByGuid(UUID uuid);
}
