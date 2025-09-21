package com.mooi.service.experiences.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mooi.service.experiences.util.DateDeserializer;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ExperienceDetailDto extends ExperienceKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 6281389010296801488L;

    private boolean isProgramation;

    @JsonDeserialize(using = DateDeserializer.class)
    private Date scheduleDate;

    private BigInteger idCategory;

    private BigDecimal cost;

    private BigInteger guestCustomer;

    private Boolean limitGuestCustomer;

    private BigInteger memberGuestCustomer;

    @NotNull(message = "La hora de inicio es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String startTime;

    @NotNull(message = "La hora de fin es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String endTime;

    private List<ExperiencesConfigDayDto> experiencesConfigDayDto;

    private ExperienceConfigImageDto experienceConfigImageDto;
}
