package com.mooi.service.catalog.repository.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.dto.auth.PermissionWithMenuIdDto;
import com.mooi.service.catalog.model.auth.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    @Query("SELECT PermissionDto(p.id, p.name, p.status) FROM Permission p")
    List<PermissionDto> findAllPrivate();

    @Query("""
        SELECT new com.mooi.service.catalog.dto.auth.PermissionWithMenuIdDto(p.id, p.name, p.guid, mp.menu.id, mp.menu.name )
        FROM Permission p
        JOIN MenuPermission mp ON p.id = mp.permission.id
        WHERE mp.menu IS NOT NULL
    """)
    List<PermissionWithMenuIdDto> findAllWithMenuId();

    Permission findByName(String name);
}
