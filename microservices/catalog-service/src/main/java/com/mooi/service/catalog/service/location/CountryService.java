package com.mooi.service.catalog.service.location;

import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.mapper.location.CountryMapper;
import com.mooi.service.catalog.model.location.Country;
import com.mooi.service.catalog.repository.location.CountryRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;
    
    public CountryService(CountryRepository countryRepository, CountryMapper countryMapper) {
        this.countryRepository = countryRepository;
        this.countryMapper = countryMapper;
    }

    public CountryDto getPublicByName(String name) {
        Country country = countryRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado: " + name));

        return countryMapper.toPublicDto(country);
    }

    public List<CountryDto> getPublic() {
        return countryMapper.toPublicDtoList(countryRepository.findByStatus(StatusConstants.ACTIVE));
    }

    public List<CountryDto> getPrivate() {
        return countryMapper.toPrivateDtoList(countryRepository.findAll());
    }

    public CountryDto create(CountryDto dto) {
        Country entity = countryMapper.toEntity(dto);
        Country saved = countryRepository.save(entity);
        return countryMapper.toPrivateDto(saved);
    }

    public CountryDto update(Long id, CountryDto dto) {
        Country country = countryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
        countryMapper.updateEntityFromDto(dto, country);
        Country updated = countryRepository.save(country);
        return countryMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if (!countryRepository.existsById(id)) {
            throw new EntityNotFoundException("Country not found");
        }
        Country country = countryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
        countryMapper.deleteEntity(countryMapper.toPrivateDto(country));
        countryRepository.save(country);
    }
}
