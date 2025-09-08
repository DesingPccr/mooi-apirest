package com.mooi.service.promotions.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mooi.service.promotions.util.DateDeserializer;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;


@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class PromotionsRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -5202064179332789464L;

    @NotNull
    private BigInteger idBranch;

    @NotNull
    private BigInteger idStatus;

    @NotNull
    private BigInteger idImages;

    @NotNull
    private String promotionsTitle;

    @NotNull
    private String promotionsDesc;

    @NotNull
    private BigInteger idTypeCustomer;

    @NotNull
    private BigInteger idTypeConfigDay;

    //@NotNull
    @JsonDeserialize(using = com.mooi.service.promotions.util.DateDeserializer.class)
    private Date startDay;

    //@NotNull
    @JsonDeserialize(using = DateDeserializer.class)
    private Date endDay;

    //@NotNull
    private Date startTime;

    //@NotNull
    private Date endTime;

    @NotNull
    private BigInteger idInterval;

}
