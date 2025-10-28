package com.mooi.service.rewards.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class RewardsBranchDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3711437190850878178L;

    private Long idBranch;
    private Boolean active;
    private Long idRewards;
}
