package com.mooi.service.catalog.service.auth;

import com.mooi.service.catalog.dto.auth.PermissionDto;
import com.mooi.service.catalog.mapper.auth.PermissionMapper;
import com.mooi.service.catalog.model.auth.Permission;
import com.mooi.service.catalog.repository.auth.PermissionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionService {
    private final PermissionRepository permissionRepository;
    private PermissionMapper permissionMapper;

    public PermissionService(PermissionRepository permissionRepository, PermissionMapper permissionMapper) {
        this.permissionRepository = permissionRepository;
        this.permissionMapper = permissionMapper;
    }


    public List<PermissionDto> getPrivate() {
        return permissionMapper.toPrivateDtoList(permissionRepository.findAll());
    }

    public PermissionDto create(PermissionDto dto) {
        Permission entity = permissionMapper.toEntity(dto);
        Permission saved = permissionRepository.save(entity);
        return permissionMapper.toPrivateDto(saved);
    }

    public PermissionDto update(Long id, PermissionDto dto) {
        Permission roles = permissionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        permissionMapper.updateEntityFromDto(dto, roles);
        Permission updated = permissionRepository.save(roles);
        return permissionMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if (!permissionRepository.existsById(id)) {
            throw new EntityNotFoundException("Permission not found");
        }
        Permission roles = permissionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        permissionMapper.deleteEntity(permissionMapper.toPrivateDto(roles));
        permissionRepository.save(roles);
    }
}
