package com.mooi.service.catalog.mapper.location;

import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.model.location.Country;
import com.mooi.shared.enums.StatusEnum;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CountryMapper {
    public CountryDto toPublicDto(Country country) {
        CountryDto dto = new CountryDto();
        dto.setId(country.getId());
        dto.setName(country.getName());
        dto.setLocaleName(country.getLocaleName());
        dto.setAbbreviation(country.getAbbreviation());
        dto.setCurrency(country.getCurrency());
        dto.setCurrencySymbol(country.getCurrencySymbol());
        dto.setPhoneCode(country.getPhoneCode());
        dto.setNationality(country.getNationality());
        dto.setLaunchStatus(country.getLaunchStatus());
        return dto;
    }

    public List<CountryDto> toPublicDtoList(List<Country> countries) {
        return countries.stream().map(this::toPublicDto).collect(Collectors.toList());
    }

    public CountryDto toPrivateDto(Country country) {
        CountryDto dto = new CountryDto();
        dto.setId(country.getId());
        dto.setName(country.getName());
        dto.setLocaleName(country.getLocaleName());
        dto.setAbbreviation(country.getAbbreviation());
        dto.setCurrency(country.getCurrency());
        dto.setCurrencySymbol(country.getCurrencySymbol());
        dto.setPhoneCode(country.getPhoneCode());
        dto.setNationality(country.getNationality());
        dto.setLaunchStatus(country.getLaunchStatus());
        dto.setStatus(country.getStatus());
        return dto;
    }

    public List<CountryDto> toPrivateDtoList(List<Country> countries) {
        return countries.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Country toEntity(CountryDto dto) {
        Country country = new Country();
        country.setName(dto.getName());
        country.setLocaleName(dto.getLocaleName());
        country.setAbbreviation(dto.getAbbreviation());
        country.setCurrency(dto.getCurrency());
        country.setCurrencySymbol(dto.getCurrencySymbol());
        country.setPhoneCode(dto.getPhoneCode());
        country.setNationality(dto.getNationality());
        return country;
    }

    public void updateEntityFromDto(CountryDto dto, Country entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getLocaleName() != null) entity.setLocaleName(dto.getLocaleName());
        if (dto.getAbbreviation() != null) entity.setAbbreviation(dto.getAbbreviation());
        if (dto.getCurrency() != null) entity.setCurrency(dto.getCurrency());
        if (dto.getCurrencySymbol() != null) entity.setCurrencySymbol(dto.getCurrencySymbol());
        if (dto.getPhoneCode() != null) entity.setPhoneCode(dto.getPhoneCode());
        if (dto.getNationality() != null) entity.setNationality(dto.getNationality());
        if( dto.getLaunchStatus() != null) entity.setLaunchStatus(dto.getLaunchStatus());
    }

    public void deleteEntity(CountryDto dto) {
        dto.setStatus(StatusEnum.DELETED);
    }
}
