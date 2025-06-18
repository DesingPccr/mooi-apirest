//package com.mooi.service.security.service;
//
//import com.mooi.service.security.model.Permission;
//import com.mooi.service.security.model.Role;
//import com.mooi.service.security.repository.PermissionRepository;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.util.List;
//
//public class PermissionService {
//
//    private static final Logger log = LoggerFactory.getLogger(PermissionService.class);
//
//    public final PermissionRepository permissionRepository;
//
//    public PermissionService(PermissionRepository permissionRepository) {
//        this.permissionRepository = permissionRepository;
//    }
//
//    public List<String> getPermissionsForUser(Long roleId) {
////        Users user = userRepository.findByUsername(username).orElseThrow();
//
//        return (List<String>) permissionRepository.findAllByRoleId(roleId).stream().map(Permission::getName).toList();
//    }
//}
