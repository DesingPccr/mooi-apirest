package com.mooi.service.rewards.dto;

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
@EqualsAndHashCode(callSuper = false)
public class RewardsBrachDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1700044348214106349L;

    private BigInteger idBranch;
    private Boolean indActive;
}
