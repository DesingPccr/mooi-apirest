package com.mooi.service.promotions.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.promotions.dto.PromotionItemDetailDto;
import com.mooi.service.promotions.dto.PromotionsBranchDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PromotionsResponse {

    private Long idPromotions;

    private Boolean indActive;

    private Date creationDate;

    private Date modificationDate;

    private Long indStatus;

    private String descStatus;

    private String guid;

    private Long idImages;

    private String promotionsTitle;

    private String promotionsDesc;

    private Long idTypeCustomer;

    private Long idTypeConfigDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date startDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date endDay;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private Time startTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private Time endTime;

    private Boolean indRepeatMonthly;

    private PromotionItemDetailDto itemsDetails;

    private List<PromotionsBranchDto> promotionsBranch;

}
