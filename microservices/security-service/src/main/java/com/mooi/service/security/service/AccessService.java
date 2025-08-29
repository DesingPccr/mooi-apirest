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

import com.mooi.service.security.dto.response.AccessResponse;
import com.mooi.service.security.model.Menu;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.repository.MenuRepository;
import com.mooi.service.security.repository.PermissionRepository;
import com.mooi.service.security.repository.RoleRepository;
import com.mooi.shared.constants.RolesConstants;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

//@Service
//@Transactional
//public class AccessService {
//    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AccessService.class);
//
//    private final MenuRepository menuRepository;
//    private final RoleRepository roleRepository;
//    private final PermissionRepository permissionRepository;
//
//    public AccessService(MenuRepository menuRepository, RoleRepository roleRepository, PermissionRepository permissionRepository) {
//        this.menuRepository = menuRepository;
//        this.roleRepository = roleRepository;
//        this.permissionRepository = permissionRepository;
//    }

    /**
     * Obtiene todos los menús y permisos del usuario según su rol
     */
//    public AccessResponse getAccessByUser(UUID userGuid, Long roleId) {
//        // Menús disponibles según el usuario
//        List<Menu> menus = menuRepository.findAllByUserGuid(userGuid);
//
//        // Permisos disponibles según el rol
//        List<String> permissions = permissionRepository.findAllByRoleId(roleId)
//                .stream()
//                .map(Permission::getName)
//                .toList();
//
//        return new AccessResponse(menus, permissions);
//    }
//
//    /**
//     * Menús disponibles para super admin
//     */
//    public List<Menu> getMenuSuperAdmin() {
//        return menuRepository.findAllByStatus("ACTIVE");
//    }
//
//    public List<String> getPermissionsForUser(Long roleId) {
////        Users user = userRepository.findByUsername(username).orElseThrow();
//
//        return permissionRepository.findAllByRoleId(roleId).stream().map(Permission::getName).toList();
//    }
//
//    public List<Menu>  getMenuByUserGuid(UUID guidUser) {
//        List<Menu> menus = menuRepository.findAllByUserGuid(guidUser);
//        return menus;
//    }
//
//
//
//
//
//}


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

    public List<Menu> getMenuByRoleGuid(UUID roleGuid) {
//        Role role = _roleRepository.findByGuid(roleGuid).orElseThrow(() ->
//                new IllegalStateException("Rol no encontrado"));
        Role role = _roleRepository.findByGuid(roleGuid);

        logger.info("Role: {}", role.getName());

//        if(role.getName() == RolesConstants.ROLE_DEVELOPER){
//            List<Menu> menus = getMenuSuperAdmin();
//            return menus;
//        }


//        List<Menu> menus = _menuRepository.findAllByRoleGuid(roleGuid);
//        return menus;

        return (Objects.equals(role.getName(), RolesConstants.ROLE_DEVELOPER))
                ? getMenuSuperAdmin()
                : getMenuByUserGuid(roleGuid);
    }

    public List<Menu>  getMenuByUserGuid(UUID roleGuid) {
        List<Menu> menus = _menuRepository.findAllByRoleGuid(roleGuid);
        return menus;
    }

    public List<Menu> getMenuSuperAdmin() {
        List<Menu> menus = _menuRepository.findAllByStatusWithPermissions();
        return menus;
    }

    public List<String> getPermissionsForUser(Long roleId) {
//        Users user = userRepository.findByUsername(username).orElseThrow();

        return _permissionRepository.findAllByRoleId(roleId).stream().map(Permission::getName).toList();
    }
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
//}
