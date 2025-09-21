package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class ExperiencesConfigDayDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -4990383249257571651L;

    private BigInteger idConfigDay;
    private BigInteger idExperienceDetail;
    private Boolean active;
}
