package com.mooi.service.promotions.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PromotionsResponse {

    private BigInteger idPromotions;
    private Boolean indActive;
    private Date creationDate;
    private Date modificationDate;
    private BigInteger idBranch;
    private Integer indStatus;
    private UUID guid;
    private BigInteger idImages;
    private String promotionsTitle;
    private String promotionsDesc;
    private BigInteger idTypeCustomer;
    private BigInteger idTypeConfigDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date startDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date endDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private Date startTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private Date endTime;

    private BigInteger idInterval;
}
