package com.mooi.service.catalog.service.location;

import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.dto.location.RegionDto;
import com.mooi.service.catalog.dto.location.RegionPublicDto;
import com.mooi.service.catalog.mapper.location.RegionMapper;
import com.mooi.service.catalog.model.location.Country;
import com.mooi.service.catalog.model.location.Region;
import com.mooi.service.catalog.repository.location.CountryRepository;
import com.mooi.service.catalog.repository.location.RegionRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RegionService {
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(RegionService.class);
    private final RegionRepository regionRepository;
    private final CountryRepository countryRepository;
    private final RegionMapper regionMapper;


    public RegionService(RegionMapper regionMapper, CountryRepository countryRepository, RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
        this.countryRepository = countryRepository;
        this.regionMapper = regionMapper;
    }

    public RegionPublicDto getPublicByName(String name) {
        Region region = regionRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Region no encontrada: " + name));

        return regionMapper.toPublicDto(region);
    }

    public List<RegionPublicDto> getPublic(UUID countryGuid) {
        return regionMapper.toPublicDtoList(regionRepository.findByCountryGuidAndStatus(countryGuid, StatusConstants.ACTIVE));
//        return regionRepository.findPublicByCountryId(countryId, StatusConstants.ACTIVE);
//        return regionRepository.findByCountryGuidAndStatus(countryGuid, StatusConstants.ACTIVE);
    }

    public List<RegionDto> getPrivate(UUID countryGuid) {
        return regionMapper.toPrivateDtoList(regionRepository.findByCountryGuid(countryGuid));

//        var regions = regionRepository.findByCountryGuid(countryGuid);
//        logger.info("Found {} regions for country {}", regions.size(), countryGuid);
//        return regions;
    }


    public RegionDto create(UUID countryGuid, RegionDto dto) {

        Country country = countryRepository.findByGuid(countryGuid);

        dto.setCountry(country);
        Region entity = regionMapper.toEntity(dto);
        Region saved = regionRepository.save(entity);

        return regionMapper.toPrivateDto(saved);



    }

//    public CountryDto create(CountryDto dto) {
//        Country entity = countryMapper.toEntity(dto);
//        Country saved = countryRepository.save(entity);
//        return countryMapper.toPrivateDto(saved);
//    }

    public RegionDto update(UUID regionGuid, RegionDto dto) {
        Region region = regionRepository.findByGuid(regionGuid).orElseThrow(() -> new EntityNotFoundException("Region not found"));
        regionMapper.updateEntityFromDto(dto, region);
        Region updated = regionRepository.save(region);
        return regionMapper.toPrivateDto(updated);
    }

//    public void delete(Long id) {
//        if (!regionRepository.existsById(id)) {
//            throw new EntityNotFoundException("Region not found");
//        }
//        Region region = regionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Region not found"));
//        regionMapper.deleteEntity(regionMapper.toPrivateDto(region));
//        regionRepository.save(region);
//    }
}
