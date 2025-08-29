package com.mooi.service.catalog.service.auth;


import com.mooi.service.catalog.dto.auth.AssignPermissionsDto;
import com.mooi.service.catalog.dto.auth.RoleMenuPermissionAssignRequest;
import com.mooi.service.catalog.dto.auth.RoleMenuPermissionDto;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.model.auth.RoleMenuPermission;
import com.mooi.service.catalog.model.auth.RoleMenuPermissionId;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.auth.PermissionRepository;
import com.mooi.service.catalog.repository.auth.RoleMenuPermissionRepository;
import com.mooi.service.catalog.repository.auth.RolesRepository;
import com.mooi.service.catalog.repository.ui.MenuRepository;
//import com.mooi.service.security.model.RoleMenuPermissionId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.UUID;

@Service
public class RoleMenuPermissionService {

//    private final RoleMenuPermissionRepository repository;
    private final RolesRepository roleRepository;
    private final MenuRepository menuRepository;
    private final PermissionRepository permissionRepository;
    private final RoleMenuPermissionRepository roleMenuPermissionRepository;


    public RoleMenuPermissionService(
            RolesRepository roleRepository,
            MenuRepository menuRepository,
            PermissionRepository permissionRepository,
            RoleMenuPermissionRepository roleMenuPermissionRepository
    ) {
        this.roleRepository = roleRepository;
        this.menuRepository = menuRepository;
        this.permissionRepository = permissionRepository;
        this.roleMenuPermissionRepository = roleMenuPermissionRepository;
    }

    public List<RoleMenuPermissionDto> getRoleMenuPermissions(UUID roleGuid) {
        return roleMenuPermissionRepository.findByRoleGuid(roleGuid);
    }

    @Transactional
    public void assignPermissions(RoleMenuPermissionAssignRequest request) {
        Role role = roleRepository.findByGuid(request.getRoleGuid())
                .orElseThrow(() -> new IllegalArgumentException("Role not found: " + request.getRoleGuid()));

        // si quieres reemplazar todas las asignaciones del rol:
        roleMenuPermissionRepository.deleteByRoleId(role.getId());

        for (AssignPermissionsDto dto : request.getAssignments()) {
            Menu menu = menuRepository.findById(dto.getMenuId())
                    .orElseThrow(() -> new IllegalArgumentException("Menu not found: " + dto.getMenuId()));
            Permission permission = permissionRepository.findById(dto.getPermissionId())
                    .orElseThrow(() -> new IllegalArgumentException("Permission not found: " + dto.getPermissionId()));

            RoleMenuPermissionId id = new RoleMenuPermissionId(
                    role.getId(),
                    menu.getId(),
                    permission.getId()
            );

            RoleMenuPermission rmp = new RoleMenuPermission();
            rmp.setId(id);
            rmp.setRole(role);
            rmp.setMenu(menu);
            rmp.setPermission(permission);

            roleMenuPermissionRepository.save(rmp);
        }
    }
}
