package com.mooi.service.catalog.repository.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.model.auth.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    @Query("SELECT PermissionDto(p.id, p.name, p.resource, p.action, p.status) FROM Permission p")
    List<PermissionDto> findAllPrivate();
}
