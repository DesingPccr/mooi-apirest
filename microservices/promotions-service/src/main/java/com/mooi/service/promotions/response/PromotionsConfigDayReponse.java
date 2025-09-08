package com.mooi.service.promotions.response;

import com.mooi.service.promotions.dto.PromotionsDayConfigDto;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@Builder
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class PromotionsConfigDayReponse implements Serializable {
    @Serial
    private static final long serialVersionUID = -6890440098939446961L;

    private List<PromotionsDayConfigDto> configDay;
}
