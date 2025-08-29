package com.mooi.service.catalog.dto.location;

import com.mooi.service.catalog.model.location.Country;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegionDto {
    private Long id;
    private Country country;
    private String name;
    private String code;
    private String zipCode;
    private String status;

    public RegionDto() {}

    public RegionDto(Long id, Country country, String name, String code, String zipCode) {
        this.id = id;
        this.country = country;
        this.name = name;
        this.code = code;
        this.zipCode = zipCode;
    }
}
