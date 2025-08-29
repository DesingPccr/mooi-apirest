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

    public PermissionService(
            PermissionRepository permissionRepository,
            PermissionMapper permissionMapper )  {
        this.permissionRepository = permissionRepository;
        this.permissionMapper = permissionMapper;
    }

    public List<PermissionDto> getPrivate() {
        return permissionMapper.toPrivateDtoList(permissionRepository.findAll());
    }

    public PermissionDto update(Long id, PermissionDto dto) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        permissionMapper.updateEntityFromDto(dto, permission);
        Permission updated = permissionRepository.save(permission);
        return permissionMapper.toPrivateDto(updated);
    }
}
