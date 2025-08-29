package com.mooi.service.catalog.service.ui;

import com.mooi.service.catalog.controller.MenuController;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.dto.ui.MenuRequest;
import com.mooi.service.catalog.mapper.ui.MenuMapper;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.auth.PermissionRepository;
import com.mooi.service.catalog.repository.ui.MenuRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class MenuService {
    private final Logger logger = org.apache.logging.log4j.LogManager.getLogger(MenuService.class);
    private final MenuRepository menuRepository;
    private final MenuMapper menuMapper;
    private final PermissionRepository permissionRepository;

//    private final static Logger logger = LoggerFactory.getLogger(MenuService.class);


    public MenuService(MenuRepository menuRepository, MenuMapper menuMapper, PermissionRepository permissionRepository) {
        this.menuRepository = menuRepository;
        this.menuMapper = menuMapper;
        this.permissionRepository = permissionRepository;
    }

    public List<MenuDto> getPrivate() {
        logger.info("Getting private menus");
        return menuMapper.toPrivateDtoList(menuRepository.findAll());
    }

    public MenuDto create(MenuDto dto) {
        Menu entity = menuMapper.toEntity(dto);
        Menu saved = menuRepository.save(entity);
        return menuMapper.toPrivateDto(saved);
    }

//    public MenuDto update(Long id, MenuDto dto) {
//        Menu menu = menuRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Menu not found"));
//        menuMapper.updateEntityFromDto(dto, menu);
//        Menu updated = menuRepository.save(menu);
//        return menuMapper.toPrivateDto(updated);
//    }

    public void update(UUID guid, MenuRequest request) {
        Menu menu = menuRepository.findByGuid(guid);
        if (menu == null) {
            throw new EntityNotFoundException("Menu not found with guid: " + guid);
        }
        menuMapper.updateEntityFromDto(request, menu);
        Menu updated = menuRepository.save(menu);
        menuMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Menu not found"));
        menu.setStatus(StatusConstants.DELETED); // Assuming you have a status field to mark as deleted
        menuRepository.save(menu);
    }

//    public void assignPermissions(Long tableId, Set<Long> permissionIds) {
//        Menu menu = menuRepository.findById(tableId)
//                .orElseThrow(() -> new RuntimeException("Role not found"));
//
//        Set<Permission> permissions = new HashSet<>(permissionRepository.findAllById(permissionIds));
//        menu.setPermissions(permissions);
//
//        menuRepository.save(menu); // Actualiza la tabla menu_permissions
//    }
//
//    public void removePermission(Long menuId, Long permissionId) {
//        logger.info("Remove permission {} from table {}", permissionId, menuId);
//        Menu menu = menuRepository.findById(menuId)
//                .orElseThrow(() -> new RuntimeException("Role not found"));
//
//        Permission permission = permissionRepository.findById(permissionId)
//                .orElseThrow(() -> new RuntimeException("Permission not found"));
//
//        menu.getPermissions().remove(permission); // Remueve el permiso del set
//        menuRepository.save(menu); // Actualiza la relación en la tabla intermedia
//    }
}
