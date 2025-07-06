package com.mooi.service.catalog.service.auth;

import com.mooi.service.catalog.dto.auth.PoliciesDto;
import com.mooi.service.catalog.mapper.auth.PoliciesMapper;
import com.mooi.service.catalog.model.auth.Policies;
import com.mooi.service.catalog.repository.auth.PoliciesRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PoliciesService {
    private final PoliciesRepository policiesRepository;
    private final PoliciesMapper policiesMapper;

    public PoliciesService(PoliciesRepository policiesRepository, PoliciesMapper policiesMapper) {
        this.policiesRepository = policiesRepository;
        this.policiesMapper = policiesMapper;
    }

    public List<PoliciesDto> getPrivate() {
        return policiesMapper.toPrivateDtoList(policiesRepository.findAll());
    }

    public PoliciesDto create(PoliciesDto dto) {
        Policies entity = policiesMapper.toEntity(dto);
        Policies saved = policiesRepository.save(entity);
        return policiesMapper.toPrivateDto(saved);
    }

    public PoliciesDto update(Long id, PoliciesDto dto) {
        Policies policies = policiesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policies not found"));
        policiesMapper.updateEntityFromDto(dto, policies);
        Policies updated = policiesRepository.save(policies);
        return policiesMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        Policies policies = policiesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policies not found"));
        policies.setStatus(StatusConstants.DELETED); // Assuming you have a status field to mark as deleted
        policiesRepository.save(policies);
    }
}
