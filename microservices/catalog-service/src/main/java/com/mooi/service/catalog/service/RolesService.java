package com.mooi.service.catalog.service;

import com.mooi.service.catalog.dto.RoleDto;
import com.mooi.service.catalog.mapper.RoleMapper;
import com.mooi.service.catalog.model.Role;
import com.mooi.service.catalog.repository.RolesRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolesService {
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

    public List<RoleDto> getPrivateRoles() {
        return roleMapper.toPrivateDtoList(rolesRepository.findAll());
    }

    public RoleDto create(RoleDto dto) {
        Role entity = roleMapper.toEntity(dto);
        Role saved = rolesRepository.save(entity);
        return roleMapper.toPrivateDto(saved);
    }

    public RoleDto update(Long id, RoleDto dto) {
        Role roles = rolesRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Role not found"));
        roleMapper.updateEntityFromDto(dto, roles);
        Role updated = rolesRepository.save(roles);
        return roleMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if (!rolesRepository.existsById(id)) {
            throw new EntityNotFoundException("Role not found");
        }
        Role roles = rolesRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Role not found"));
        roleMapper.deleteEntity(roleMapper.toPrivateDto(roles));
        rolesRepository.save(roles);
    }
}
