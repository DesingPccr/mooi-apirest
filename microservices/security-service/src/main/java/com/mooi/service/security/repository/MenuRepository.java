package com.mooi.service.security.repository;

import com.mooi.service.security.model.Menu;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface MenuRepository extends JpaRepository<Menu, UUID> {

    @Query("""
        select distinct m from Menu m
        join m.permissions p
        join p.roles r
        join r.userRoles ur
        join ur.user u
        where u.guid = :guid
        and m.status = 'ACTIVE'
        order by m.order asc
    """)
    List<Menu> findAllByUserGuid(@Param("guid") UUID guid);

    List<Menu> findAllByStatus(String status);
}

