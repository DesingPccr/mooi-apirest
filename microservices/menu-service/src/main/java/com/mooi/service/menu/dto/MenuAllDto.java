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
@AllArgsConstructor
@NoArgsConstructor
public class MenuAllDto implements Serializable {

    @Serial
    private static final long serialVersionUID = -208524411749523821L;

    private BigInteger id;
}
