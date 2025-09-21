package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Time;
import java.util.Date;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ExperienceDetailDto extends ExperienceKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 6281389010296801488L;

    private Date scheduleDate;
    private BigInteger idCategory;
    private Double cost;
    private BigInteger guestCustomer;
    private BigInteger tieneLimitGuestCustomer;
    private BigInteger limitGuestCustomer;
    private Time startTime;
    private Time endTime;
    private ExperiencesConfigDayDto experiencesConfigDayDto;
    private ExperienceConfigImageDto experienceConfigImageDto;
}
