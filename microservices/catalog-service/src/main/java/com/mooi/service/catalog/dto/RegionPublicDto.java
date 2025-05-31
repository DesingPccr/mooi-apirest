package com.mooi.service.catalog.dto;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegionPublicDto {
    private Long id;
    private Long countryId;
    private String name;
    private String zipCode;

    public RegionPublicDto() {}

//    public RegionDto(Long id, Long countryId, String name, String code, String zipCode, StatusEnum status) {
//        this.id = id;
//        this.countryId = countryId;
//        this.name = name;
//        this.code = code;
//        this.zipCode = zipCode;
//        this.status = status;
//    }

}
