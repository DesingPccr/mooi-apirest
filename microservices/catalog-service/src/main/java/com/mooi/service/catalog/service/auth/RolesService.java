package com.mooi.service.catalog.service.auth;

import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.mapper.auth.RoleMapper;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.repository.auth.RolesRepository;
import com.mooi.shared.constants.StatusConstants;
import com.mooi.shared.enums.StatusEnum;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolesService {
    Logger logger = org.slf4j.LoggerFactory.getLogger(RolesService.class);
    private final RolesRepository rolesRepository;
    private final RoleMapper roleMapper;

    public RolesService(RolesRepository rolesRepository, RoleMapper roleMapper) {
        this.rolesRepository = rolesRepository;
        this.roleMapper = roleMapper;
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
        return roleMapper.toPrivateDtoList(rolesRepository.findAll());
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
}
