package com.mooi.service.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegionDto {
    private Long id;
    private Long countryId;
    private String name;
    private String zipCode;

}
