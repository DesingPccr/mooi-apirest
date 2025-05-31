package com.mooi.service.catalog.service;

import com.mooi.service.catalog.dto.RegionDto;
import com.mooi.service.catalog.dto.RegionPublicDto;
import com.mooi.service.catalog.mapper.RegionMapper;
import com.mooi.service.catalog.model.Region;
import com.mooi.service.catalog.repository.RegionRepository;
import com.mooi.shared.constants.StatusConstants;
import com.mooi.shared.enums.StatusEnum;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionService {
    private final RegionRepository regionRepository;
    private final RegionMapper regionMapper;


    public RegionService(RegionMapper regionMapper, RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
        this.regionMapper = regionMapper;
    }

    public RegionPublicDto getPublicByName(String name) {
        Region region = regionRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Region no encontrada: " + name));

        return regionMapper.toPublicDto(region);
    }

    public List<Region> getPublic(Long countryId) {
//        return regionMapper.toPublicDtoList(regionRepository.findPublicByCountryId(countryId, StatusConstants.ACTIVE));
        return regionRepository.findPublicByCountryId(countryId, StatusConstants.ACTIVE);
    }

    public List<Region> getPrivate(Long countryId) {
        return regionRepository.findPrivateByCountryId(countryId);
    }


    public RegionDto create(RegionDto dto) {
        Region entity = regionMapper.toEntity(dto);
        Region saved = regionRepository.save(entity);
        return regionMapper.toPrivateDto(saved);
    }

    public RegionDto update(Long id, RegionDto dto) {
        Region region = regionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Region not found"));
        regionMapper.updateEntityFromDto(dto, region);
        Region updated = regionRepository.save(region);
        return regionMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if (!regionRepository.existsById(id)) {
            throw new EntityNotFoundException("Region not found");
        }
        Region region = regionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Region not found"));
        regionMapper.deleteEntity(regionMapper.toPrivateDto(region));
        regionRepository.save(region);
    }
}
