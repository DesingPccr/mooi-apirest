package com.mooi.service.catalog.dto.location;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CountryDto {
    private Long id;
    private String name;
    private String localeName;
    private String abbreviation;
    private String currency;
    private String currencySymbol;
    private String phoneCode;
    private String nationality;
    private String launchStatus;
    private StatusEnum status;

  public CountryDto() {}

//    public CountryDto(Long id, String name, String code, String localeName, String abbreviation,
//                    String currency, String currencySymbol, String phoneCode, String nationality, String launchStatus, StatusEnum status){
//        this.id = id;
//        this.name = name;
//        this.code = code;
//        this.localeName = localeName;
//        this.abbreviation = abbreviation;
//        this.currency = currency;
//        this.currencySymbol = currencySymbol;
//        this.phoneCode = phoneCode;
//        this.nationality = nationality;
//        this.launchStatus = launchStatus;
//        this.status = status;
//    }
}
