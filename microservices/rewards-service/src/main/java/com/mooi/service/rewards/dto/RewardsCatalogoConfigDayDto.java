package com.mooi.service.rewards.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class RewardsCatalogoConfigDayDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 5818021565733394663L;

    private Long id;
    private String description;
    private Boolean active;
}
