package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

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
    // Recibimos en formato "hh:mm AM/PM"
    @Pattern(regexp = "^([1-9]|1[0-2]):[0-5][0-9] (AM|PM)$", message = "Invalid time format. Please use hh:mm AM/PM")
    private String openingTime;
    @Pattern(regexp = "^([1-9]|1[0-2]):[0-5][0-9] (AM|PM)$", message = "Invalid time format. Please use hh:mm AM/PM")
    private String closingTime;

    // Opcional
    @Size(max = 255)
    private String website;

    // Dias de semana seleccionados
    private List<DiaSemanaRequest> diasDeSemana;
}
