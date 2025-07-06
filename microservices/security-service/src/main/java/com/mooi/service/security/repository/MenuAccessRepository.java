//package com.mooi.service.security.repository;
//
//import com.mooi.service.security.model.MenuAccess;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface MenuAccessRepository extends JpaRepository<MenuAccess, Long> {
//
//    @Query("SELECT ma FROM MenuAccess ma JOIN ma.role JOIN ma.menu JOIN ma.module WHERE ma.roleId = :roleId")
//    List<MenuAccess> findMenuAccessesByRoleId(Long roleId);
//}
