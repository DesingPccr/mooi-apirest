package com.mooi.service.security.service;

import com.mooi.service.security.model.Menu;
import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.repository.MenuRepository;
import com.mooi.service.security.repository.PermissionRepository;
import com.mooi.service.security.repository.RoleRepository;
import com.mooi.shared.constants.RolesConstants;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class AccessService {
    private final MenuRepository _menuRepository;
    private final RoleRepository _roleRepository;

    public final PermissionRepository _permissionRepository;

    public AccessService(MenuRepository menuRepository, RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this._menuRepository = menuRepository;
        this._roleRepository = roleRepository;
        this._permissionRepository = permissionRepository;
    }

    public List<Menu> getMenuByRoleGuid(UUID roleGuid) {
        Role role = _roleRepository.findByGuid(roleGuid);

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
        return _permissionRepository.findAllByRoleId(roleId).stream().map(Permission::getName).toList();
    }
}