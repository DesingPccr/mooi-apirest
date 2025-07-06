package com.mooi.service.catalog.dto.location;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegionDto {
    private Long id;
    private Long countryId;
    private String name;
    private String code;
    private String zipCode;
    private StatusEnum status;

    public RegionDto() {}

    public RegionDto(Long id, Long countryId, String name, String code, String zipCode) {
        this.id = id;
        this.countryId = countryId;
        this.name = name;
        this.code = code;
        this.zipCode = zipCode;
    }

//    public RegionDto(Long id, Long countryId, String name, String code, String zipCode, StatusEnum status) {
//        this.id = id;
//        this.countryId = countryId;
//        this.name = name;
//        this.code = code;
//        this.zipCode = zipCode;
//        this.status = status;
//    }

}
