package com.mooi.service.catalog.service.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.dto.auth.PermissionRequest;
import com.mooi.service.catalog.mapper.auth.PermissionMapper;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.auth.PermissionRepository;
//import com.mooi.service.catalog.repository.auth.RolesPermissionRepository;
import com.mooi.service.catalog.repository.auth.RolesRepository;
//import com.mooi.service.catalog.repository.ui.MenuPermissionRepository;
import com.mooi.service.catalog.repository.ui.MenuRepository;
import com.mooi.shared.util.StringFormatter;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PermissionService {
    private static Logger logger = LoggerFactory.getLogger(PermissionService.class);

    private final PermissionRepository permissionRepository;
    private final MenuRepository menuRepository;
//    private final MenuPermissionRepository menuPermissionRepository;
    private final RolesRepository rolesRepository;
//    private final RolesPermissionRepository rolesPermissionRepository;
    private PermissionMapper permissionMapper;

    public PermissionService(
            PermissionRepository permissionRepository,
            MenuRepository menuRepository,
//            MenuPermissionRepository menuPermissionRepository,
            RolesRepository rolesRepository,
//            RolesPermissionRepository rolesPermissionRepository,
            PermissionMapper permissionMapper )  {
        this.permissionRepository = permissionRepository;
        this.menuRepository = menuRepository;
//        this.menuPermissionRepository = menuPermissionRepository;
        this.rolesRepository = rolesRepository;
//        this.rolesPermissionRepository = rolesPermissionRepository;
        this.permissionMapper = permissionMapper;
    }

    public List<PermissionDto> getPrivate() {
        return permissionMapper.toPrivateDtoList(permissionRepository.findAll());
    }



//    public void create(PermissionRequestDto dto) {
//        Menu menu = menuRepository.findByGuid(dto.getMenuGuid());
//        if (menu == null) {
//            throw new EntityNotFoundException("Menu not found with guid: " + dto.getMenuGuid());
//        }
//
//        Role role = rolesRepository.findByGuid(dto.getRoleGuid());
//        if (role == null) {
//            throw new EntityNotFoundException("Role not found with guid: " + dto.getRoleGuid());
//        }
//
//        String nombrePermiso = StringFormatter.eliminarEspacios(StringFormatter.formatearPermiso(menu.getName())).toUpperCase() + "_" + dto.getPermission().toUpperCase();
//
//        PermissionDto newDto = new PermissionDto();
//        newDto.setName(menu.getName());
//
//        // Creo el permiso
//        Permission entity = permissionMapper.toEntity(newDto);
//        Permission saved = permissionRepository.save(entity);
//
//    }

//    public void create(PermissionRequest dto) {
//        // 1. Validar que menú y rol existan
//        logger.info("Validar que menú y rol existan");
//        Menu menu = menuRepository.findByGuid(dto.getMenuGuid());
//        if (menu == null) {
//            logger.error("Menu no exist");
//            throw new EntityNotFoundException("Menu not found with guid: " + dto.getMenuGuid());
//        }
//
//        Role role = rolesRepository.findByGuid(dto.getRoleGuid());
//        if (role == null) {
//            logger.error("Role no exist");
//            throw new EntityNotFoundException("Role not found with guid: " + dto.getRoleGuid());
//        }
//
//        // 2. Construir el nombre del permiso
//        logger.info("Construir el nombre del permiso");
//        String nombrePermiso = StringFormatter.eliminarEspacios(
//                        StringFormatter.formatearPermiso(menu.getName()))
//                .toUpperCase() + "_" + dto.getPermission().toUpperCase();
//
//        // 3. Buscar si ya existe el permiso por nombre
//        logger.info("Buscar si ya existe el permiso por nombre");
//        Permission permission = permissionRepository.findByName(nombrePermiso);
//        if (permission == null) {
//            // Crear nuevo permiso si no existe
//            logger.info("Crear nuevo permiso");
//            PermissionDto newDto = new PermissionDto();
//            newDto.setName(nombrePermiso);
//            permission = permissionRepository.save(permissionMapper.toEntity(newDto));
//        }
//
////        Long permissionId = permission.getId();
//
//        // 4. Registrar en auth.role_permissions si no existe
//        logger.info("verificar si el rol: " + role.getId() + " y el permiso: " + permission.getId() + " ya existen en auth.role_permissions");
//        boolean roleHasPermission = rolesPermissionRepository.existsByRoleIdAndPermissionId(role.getId(), permission.getId());
//        logger.info("Rol existe el permiso: " + roleHasPermission);
//        if (!roleHasPermission) {
//            logger.info("Registrar en auth.role_permissions si no existe");
//            rolesPermissionRepository.saveRolePermission(role.getId(), permission.getId());
////            RolePermission rolePermission = new RolePermission();
////            rolePermission.setRole(role);
////            rolePermission.setPermission(permission);
////            rolesPermissionRepository.save(rolePermission);
////            rolesPermissionRepository.saveRolePermission(role.getId(), permission.getId());
//        }
//
//        // 5. Registrar en ui.menu_permission si no existe
//        boolean menuHasPermission = menuPermissionRepository.existsByMenuIdAndPermissionId(menu.getId(), permission.getId());
//        logger.info("verificar si el menu: " + menu.getId() + " y el permiso: " + permission.getId() + " ya existen en ui.menu_permission");
//        logger.info("Menu existe el permiso: " + menuHasPermission);
//        if (!menuHasPermission) {
//            logger.info("Registrar en auth.menu_permissions si no existe");
//            menuPermissionRepository.saveMenuPermission(menu.getId(), permission.getId());
////            menuPermissionRepository.saveMenuPermission(menu.getId(), permissionId);
////            MenuPermission menuPermission = new MenuPermission();
////            menuPermission.setMenu(menu);
////            menuPermission.setPermission(permission);
////            menuPermissionRepository.save(menuPermission);
//        }
//    }


    public PermissionDto update(Long id, PermissionDto dto) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        permissionMapper.updateEntityFromDto(dto, permission);
        Permission updated = permissionRepository.save(permission);
        return permissionMapper.toPrivateDto(updated);
    }

//    public void delete(PermissionRequestDto dto) {
//        // 1. Validar que menú y rol existan
//        Menu menu = menuRepository.findByGuid(dto.getMenuGuid());
//        if (menu == null) {
//            throw new EntityNotFoundException("Menu not found with guid: " + dto.getMenuGuid());
//        }
//
//        Role role = rolesRepository.findByGuid(dto.getRoleGuid());
//        if (role == null) {
//            throw new EntityNotFoundException("Role not found with guid: " + dto.getRoleGuid());
//        }
//    }
//    @Transactional
//    public void delete(PermissionRequest dto) {
//        // 1. Validar existencia del menú y rol
//        logger.info("Validar que men<UNK> y rol existan");
//        Menu menu = menuRepository.findByGuid(dto.getMenuGuid());
//        if (menu == null) {
//            logger.error("Menu no exist");
//            throw new EntityNotFoundException("Menu not found with guid: " + dto.getMenuGuid());
//        }
//
//        Role role = rolesRepository.findByGuid(dto.getRoleGuid());
//        if (role == null) {
//            logger.error("Role no exist");
//            throw new EntityNotFoundException("Role not found with guid: " + dto.getRoleGuid());
//        }
//
//        // 2. Reconstruir el nombre del permiso como en create()
//        logger.info("Construir el nombre del permiso");
//        String nombrePermiso = StringFormatter.eliminarEspacios(
//                        StringFormatter.formatearPermiso(menu.getName()))
//                .toUpperCase() + "_" + dto.getPermission().toUpperCase();
//
//        // 3. Buscar el permiso
//        logger.info("Buscar si ya existe el permiso: " + nombrePermiso);
//        Permission permission = permissionRepository.findByName(nombrePermiso);
//        if (permission == null) {
//            logger.info("Permission not found with name: " + nombrePermiso);
//            throw new EntityNotFoundException("Permission not found with name: " + nombrePermiso);
//        }
//
//        Long permissionId = permission.getId();
//
//        // 4. Eliminar de ui.menu_permission si existe
//        if (menuPermissionRepository.existsByMenuIdAndPermissionId(menu.getId(), permissionId)) {
//            logger.info("Eliminar menu " + menu.getId() + " y permiso: " + permissionId + " de ui.menu_permission");
//            menuPermissionRepository.deleteByMenuIdAndPermissionId(menu.getId(), permissionId);
//        }
//
//        // 5. Eliminar de auth.role_permissions si existe
//        if (rolesPermissionRepository.existsByRoleIdAndPermissionId(role.getId(), permissionId)) {
//            logger.info("Eliminar rol " + role.getId() + " y permiso: " + permissionId + " de auth.role_permissions");
//            rolesPermissionRepository.deleteByRoleIdAndPermissionId(role.getId(), permissionId);
//        }
//    }
//
//
////    public void delete(Long id) {
////        Permission permission = permissionRepository.findById(id)
////                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
////        permission.setStatus(StatusConstants.DELETED); // Assuming you have a status field to mark as deleted
////        permissionRepository.save(permission);
////    }
}
