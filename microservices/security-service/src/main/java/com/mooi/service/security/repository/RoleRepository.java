package com.mooi.service.security.repository;

import com.mooi.service.security.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoleRepository  extends JpaRepository<Role, Long> {
    Role findByGuid (UUID guid);

//    Optional<Role> findByGuid(UUID guid);
}
