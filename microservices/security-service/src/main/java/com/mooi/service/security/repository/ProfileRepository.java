package com.mooi.service.security.repository;

import com.mooi.service.security.model.Profile;
import com.mooi.service.security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    @Query("SELECT p FROM Profile p WHERE p.identityDocument = :identityDocument")
    Optional<Profile> findByIdentityDocument(String identityDocument);
}
