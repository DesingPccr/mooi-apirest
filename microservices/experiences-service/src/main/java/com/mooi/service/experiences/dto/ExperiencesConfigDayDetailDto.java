package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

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
    private String diaDesc;
}
