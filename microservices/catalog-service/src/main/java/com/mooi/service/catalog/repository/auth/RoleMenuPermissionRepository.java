package com.mooi.service.catalog.repository.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.dto.auth.RoleMenuPermissionDto;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.auth.RoleMenuPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.UUID;

//@Repository
//public interface RoleMenuPermissionRepository extends Repository<RoleMenuPermissionRepository, Long> {
//
//    @Query("""
//           SELECT new com.mooi.service.catalog.dto.auth.RoleMenuPermissionDto(
//                rmp.menu.id,
//                rmp.permission.id
//           )
//           FROM RoleMenuPermission rmp
//           JOIN rmp.role r
//
//           WHERE r.guid = :roleGuid
//           """)
//    List<RoleMenuPermissionDto> findByRoleGuid(@Param("roleGuid") UUID roleGuid);
//}

@Repository
public interface RoleMenuPermissionRepository extends JpaRepository<RoleMenuPermission, Long> {

    @Query("""
           SELECT new com.mooi.service.catalog.dto.auth.RoleMenuPermissionDto(
                rmp.menu.id,
                rmp.permission.id,
                rmp.role.id
              )
           FROM RoleMenuPermission rmp
           JOIN rmp.role r
           WHERE r.guid = :roleGuid
          """)
    List<RoleMenuPermissionDto> findByRoleGuid(@Param("roleGuid") UUID roleGuid);

    void deleteByRoleId(Long roleId);
}