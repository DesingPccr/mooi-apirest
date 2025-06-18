package com.mooi.service.security.repository;

import com.mooi.service.security.model.Permission;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

    @Query("""
        select p from Permission p
        join p.roles r
        where r.id = :roleId
    """)
    List<Permission> findAllByRoleId(@Param("roleId") Long roleId);
}
