package com.mooi.service.experiences.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.experiences.dto.ExperienceKeyDto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;

@Data
@SuperBuilder
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class ExperiencesResponse extends ExperienceKeyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = -58855551336804122L;

}
