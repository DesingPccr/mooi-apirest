package com.mooi.service.rewards.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode
@AllArgsConstructor
public class RewardsBusinessDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 7582783256852765168L;
    private Long idBusiness;
    private Long idBusinessBranch;
    private String nameBranch;
    private String address;
    private String status;
}
