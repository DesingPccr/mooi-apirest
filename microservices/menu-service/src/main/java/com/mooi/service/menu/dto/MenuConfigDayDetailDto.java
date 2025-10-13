package com.mooi.service.menu.dto;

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
public class MenuConfigDayDetailDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 8334825324448783844L;

    private BigInteger idConfigDay;
    private BigInteger idMenuDetail;
    private Boolean active;
}
