package com.mooi.service.security.service;
//
//import com.mooi.service.security.dto.response.MenuItemDto;
//import com.mooi.service.security.dto.response.MenuModuleDto;
//import com.mooi.service.security.model.MenuAccess;
//import com.mooi.service.security.repository.MenuAccessRepository;
//import org.slf4j.Logger;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;

import com.mooi.service.security.model.Menu;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.repository.MenuRepository;
import com.mooi.service.security.repository.PermissionRepository;
import com.mooi.service.security.repository.RoleRepository;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AccessService {
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AccessService.class);

    private final MenuRepository _menuRepository;
    private final RoleRepository _roleRepository;

    public final PermissionRepository _permissionRepository;

    public AccessService(MenuRepository menuRepository, RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this._menuRepository = menuRepository;
        this._roleRepository = roleRepository;
        this._permissionRepository = permissionRepository;
    }

    public List<Menu>  getMenuByUserGuid(UUID guidUser) {
        logger.info("Fetching menus for user with ID: {}", guidUser);
        List<Menu> menus = _menuRepository.findAllByUserGuid(guidUser);
        logger.info("Found {} menus for user with ID: {}", menus.size(), guidUser);
        logger.info("menus: {}", menus);
        return menus;
    }

    public List<Menu> getMenuSuperAdmin() {
        logger.info("Fetching menus for super admin");
        List<Menu> menus = _menuRepository.findAll();
        logger.info("Found {} menus for user super admin", menus.size());
        logger.info("menus: {}", menus);
        return menus;
    }

    public List<String> getPermissionsForUser(Long roleId) {
//        Users user = userRepository.findByUsername(username).orElseThrow();

        return _permissionRepository.findAllByRoleId(roleId).stream().map(Permission::getName).toList();
    }
//
//    public List<MenuModuleDto> getMenuAccess(Long roleId) {
//        logger.info("Fetching active menu access");
//        List<MenuAccess> accesses = accessRepository.findMenuAccessesByRoleId(roleId);
//
//        logger.info("Found {} active menu access", accesses.size());
//
//        // Agrupar menús por módulo
//        Map<String, List<MenuItemDto>> grouped = accesses.stream().collect(Collectors.groupingBy(
//                ma -> ma.getModule().getName(),
//                Collectors.mapping(ma -> new MenuItemDto(
//                        ma.getMenu().getName(),
//                        ma.getMenu().getIcon(),
//                        List.of(ma.getMenu().getLink()) // routerLink es un array
//                ), Collectors.toList())
//        ));
//        logger.info(grouped.toString());
//
//        // Construir respuesta final con módulos
//        return accesses.stream()
//                .map(MenuAccess::getModule)
//                .distinct()
//                .map(module -> new MenuModuleDto(
//                        module.getName(),                 // label
//                        module.getIcon(),                // icon
//                        grouped.get(module.getName())    // items
//                ))
//                .collect(Collectors.toList());
//    }
}
