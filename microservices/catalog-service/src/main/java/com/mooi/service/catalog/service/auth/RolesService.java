package com.mooi.service.catalog.service.auth;

import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.dto.auth.RolePermissionWithMenuIdDto;
import com.mooi.service.catalog.mapper.auth.RoleMapper;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.repository.auth.PermissionRepository;
import com.mooi.service.catalog.repository.auth.RolesRepository;
import com.mooi.service.catalog.service.ui.MenuService;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RolesService {
    private final Logger logger = org.apache.logging.log4j.LogManager.getLogger(RolesService.class);
    private final RolesRepository rolesRepository;
    private final RoleMapper roleMapper;
    private final PermissionRepository permissionRepository;

    public RolesService(RolesRepository rolesRepository, RoleMapper roleMapper, PermissionRepository permissionRepository) {
        this.rolesRepository = rolesRepository;
        this.roleMapper = roleMapper;
        this.permissionRepository = permissionRepository;
    }

    public RoleDto getPublicRoleByName(String name) {
        Role roles = rolesRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado: " + name));

        return roleMapper.toPublicDto(roles);
    }

    public List<RoleDto> getPublicRoles() {
        return roleMapper.toPublicDtoList(rolesRepository.findByStatus(StatusConstants.ACTIVE));
    }

    public List<RoleDto> getPrivate() {
        logger.info("Getting private roles");
        return roleMapper.toPrivateDtoList(rolesRepository.findAll());
    }

    public List<RolePermissionWithMenuIdDto> getRolesPermissionWithMenuPrivate() {
        return roleMapper.toRolePermissionWithMenuIdPrivateDtoList(rolesRepository.findAll());
    }


    public RoleDto create(RoleDto dto) {
        Role entity = roleMapper.toEntity(dto);
        Role saved = rolesRepository.save(entity);
        return roleMapper.toPrivateDto(saved);
    }

    public RoleDto update(Long id, RoleDto dto) {
        logger.info("Updating role with ID: {}", id);
        logger.info("Updating role: {}", dto);
        Role roles = rolesRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Role not found"));
        roleMapper.updateEntityFromDto(dto, roles);
        Role updated = rolesRepository.save(roles);
        return roleMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        Role role = rolesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        role.setStatus(StatusConstants.DELETED);

        rolesRepository.save(role);
    }

//    public void assignPermissions(Long tableId, Set<Long> permissionIds) {
//        Role role = rolesRepository.findById(tableId)
//                .orElseThrow(() -> new RuntimeException("Role not found"));
//
//        Set<Permission> permissions = new HashSet<>(permissionRepository.findAllById(permissionIds));
//        role.setPermissions(permissions);
//
//        rolesRepository.save(role); // Actualiza la tabla role_permissions
//    }
//
//    public void removePermission(Long roleId, Long permissionId) {
//        Role role = rolesRepository.findById(roleId)
//                .orElseThrow(() -> new RuntimeException("Role not found"));
//
//        Permission permission = permissionRepository.findById(permissionId)
//                .orElseThrow(() -> new RuntimeException("Permission not found"));
//
//        role.getPermissions().remove(permission); // Remueve el permiso del set
//        rolesRepository.save(role); // Actualiza la relación en la tabla intermedia
//    }



}
