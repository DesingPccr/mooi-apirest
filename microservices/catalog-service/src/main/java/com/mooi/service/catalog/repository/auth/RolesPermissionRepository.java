//package com.mooi.service.catalog.repository.auth;
//
//import com.mooi.service.catalog.model.auth.RolePermission;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//public interface RolesPermissionRepository extends JpaRepository<RolePermission, Long> {
//    boolean existsByRoleIdAndPermissionId(Long roleId, Long permissionId);
//
////    void saveRolePermission(Long roleId, Long permissionId);
//    @Modifying
//    @Transactional
//    @Query(value = "INSERT INTO auth.role_permissions (role_id, permission_id) VALUES (:roleId, :permissionId)", nativeQuery = true)
//    void saveRolePermission(@Param("roleId") Long roleId, @Param("permissionId") Long permissionId);
//
//    void deleteByRoleIdAndPermissionId(Long roleId, Long permissionId);
//
//}
