package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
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


    public ExperienceKeyDto(String title, String descripcion){
        this.title = title;
        this.descripcion = descripcion;
    }
}
