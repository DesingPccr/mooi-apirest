package com.mooi.service.catalog.repository;

import com.mooi.service.catalog.dto.RoleDto;
import com.mooi.service.catalog.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Role, Long> {
    @Query("SELECT RolesDto(r.id, r.name, r.description, r.status) FROM Role r")
    List<RoleDto> findAllPrivate();

    @Query(
            value = "SELECT * FROM auth.roles r WHERE r.status = CAST(:status AS shared.status_enum)",
            nativeQuery = true
    )
    List<Role> findByStatus(String status);

    @Query("SELECT r FROM Role r WHERE r.name = :name")
    Optional<Role> findByName(String name);
}
