package com.mooi.service.experiences.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ExperiencesConfigDayDetailDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 2631703381651412060L;

    private Long idConfigDay;
    private Integer idExperienceDetail;
    private Boolean active;
}
