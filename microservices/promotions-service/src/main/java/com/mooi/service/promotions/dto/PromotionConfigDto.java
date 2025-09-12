package com.mooi.service.promotions.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class PromotionConfigDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 5455247669894791715L;

    private Long idPromotions;
    private Long idBranch;
    //private String uuid;
    private Long idStatus;
    private String descStatus;
    private String title;
    private String description;
    private Long idTypeCustomer;
    private String descTypeCustomer;
    private Long idDay;
    private String descDay;
    private Date startDay;
    private Date endDay;
    private Time startTime;
    private Time endTime;
    private Boolean indActive;
    private Boolean indRepeatMonthly;


}
