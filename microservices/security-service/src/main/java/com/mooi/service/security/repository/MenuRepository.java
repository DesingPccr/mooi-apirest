package com.mooi.service.security.repository;

import com.mooi.service.security.model.Menu;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface MenuRepository extends JpaRepository<Menu, UUID> {


    @Query("""
        select distinct m
        from Menu m
        join RoleMenuPermission rmp on rmp.menu = m
        where rmp.role.guid  = :guid
          and m.status = 'ACTIVE'
        order by m.menuOrder asc
    """)
    List<Menu> findAllByRoleGuid(@Param("guid") UUID guid);


//    @Query("""
//        select distinct m from Menu m
//        join r.userRoles ur
//        join ur.user u
//        where u.guid = :guid
//        and m.status = 'ACTIVE'
//        order by m.order asc
//    """)
//    List<Menu> findAllByUserGuid(@Param("guid") UUID guid);

    List<Menu> findAllByStatus(String status);

    @Query("""
       SELECT DISTINCT m 
       FROM Menu m 
       WHERE m.status = 'ACTIVE'
       """)
    List<Menu> findAllByStatusWithPermissions();
//
//    @Query("""
//       SELECT DISTINCT m
//       FROM Menu m
//       LEFT JOIN FETCH m.permissions
//       JOIN m.roles r
//       JOIN r.users u
//       WHERE u.guid = :guidUser
//       """)
//    List<Menu> findAllByUserGuidWithPermissions(@Param("guidUser") UUID guidUser);


}

