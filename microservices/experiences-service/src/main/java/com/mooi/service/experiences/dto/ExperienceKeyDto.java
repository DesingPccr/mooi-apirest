package com.mooi.service.experiences.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@SuperBuilder
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3098271369969242995L;

    private BigInteger id;

    private String title;
    private String descripcion;


}
