package com.mooi.service.menu.response.request;

import com.mooi.service.menu.dto.MenuDetailDto;
import com.mooi.service.menu.dto.MenuKeyDto;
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
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MenuRequest extends MenuKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -8672979775665781156L;

    private BigInteger idBranch;
    private Integer idStatus;

    private MenuDetailDto menuDetailDto;
}
