package com.mooi.service.rewards.dto;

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
public class RewardsKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -7932137955631786235L;

    private BigInteger id;
    private String title;
    private String descripcion;

    public RewardsKeyDto(String title, String descripcion){
        this.title = title;
        this.descripcion = descripcion;
    }
}
