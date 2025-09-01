package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalTime;

import jakarta.validation.constraints.*;

@Getter
@Setter
public class BusinessBranchesRequest {
    private Long id;
    @NotBlank
    @Size(max = 255)
    private String name;
    @NotBlank
    @Size(max = 500)
    private String address;
    @Size(max = 30)
    private String phone;
    @NotNull
    private Long countryId;
    @NotNull
    private Long regionId;
    @DecimalMin(value = "-90.0")
    @DecimalMax(value = "90.0")
    private BigDecimal latitude;
    @DecimalMin(value = "-180.0")
    @DecimalMax(value = "180.0")
    private BigDecimal longitude;
    private LocalTime openingTime;
    private LocalTime closingTime;
}
