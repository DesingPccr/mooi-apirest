//package com.mooi.service.catalog.repository.ui;
//
//import com.mooi.service.catalog.model.ui.MenuPermission;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//public interface MenuPermissionRepository extends JpaRepository<MenuPermission, Long> {
//    boolean existsByMenuIdAndPermissionId(Long menuId, Long permissionId);
//
//    @Modifying
//    @Transactional
//    @Query(value = "INSERT INTO ui.menu_permission (menu_id, permission_id) VALUES (:menuId, :permissionId)", nativeQuery = true)
//    void saveMenuPermission(@Param("menuId") Long menuId, @Param("permissionId") Long permissionId);
//
//    void deleteByMenuIdAndPermissionId(Long menuId, Long permissionId);
//
//}
