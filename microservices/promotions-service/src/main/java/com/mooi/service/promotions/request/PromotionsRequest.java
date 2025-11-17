package com.mooi.service.promotions.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mooi.service.promotions.dto.PromotionsBrachesDto;
import com.mooi.service.promotions.dto.PromotionsBranchDto;
import com.mooi.service.promotions.dto.PromotionsDayConfigDto;
import com.mooi.service.promotions.model.PromotionsBranch;
import com.mooi.service.promotions.util.DateDeserializer;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;


@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -5202064179332789464L;

    private List<PromotionsBranchDto> promotionsBranch;

    private Long idBusiness;

    private BigInteger idStatus;

    private BigInteger idImages;

    private String promotionsTitle;

    private String promotionsDesc;

    private BigInteger idTypeCustomer;

    private List<PromotionsDayConfigDto> typeConfigDay;

    @JsonDeserialize(using = DateDeserializer.class)
    private Date startDay;

    @JsonDeserialize(using = DateDeserializer.class)
    private Date endDay;

    @NotNull(message = "La hora de inicio es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String startTime;

    @NotNull(message = "La hora de inicio es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String endTime;

    private Boolean indRepeatMonthly;
}
