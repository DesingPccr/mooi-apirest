package com.mooi.service.promotions.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class PromotionsBranchDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 755812975954011113L;

    private Long idBranch;
    private Boolean indActive;
    private Long idPromotions;
}
