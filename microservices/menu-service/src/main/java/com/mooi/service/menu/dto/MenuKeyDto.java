package com.mooi.service.menu.dto;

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
public class MenuKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3098271369969242995L;

    private BigInteger id;

    private String title;
    private String descripcion;


    public MenuKeyDto(String title, String descripcion){
        this.title = title;
        this.descripcion = descripcion;
    }
}
