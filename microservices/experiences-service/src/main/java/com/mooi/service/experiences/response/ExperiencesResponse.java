package com.mooi.service.experiences.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.experiences.dto.ExperienceKeyDto;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class ExperiencesResponse extends ExperienceKeyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = -58855551336804122L;

    @Builder(builderMethodName = "builderExperiencesResponse")
    public ExperiencesResponse(Long idExperience, BigInteger id, String title, String descripcion) {
        super(id, title, descripcion);
    }
}
