package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceImageDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 4930718203971756296L;

    private Long idMaestro;
    private Long idMaestroDatail;
    private String name;
    private String status;
}
