package com.mooi.service.promotions.response;

import com.mooi.service.promotions.dto.PromotionsBrachesDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsBranchesResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = -2282043853220803371L;

    private List<PromotionsBrachesDto> branches;
}
