package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

@Data
@SuperBuilder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceAllDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -435183824067074941L;

    private Long idExperience;
    private Long idExperieceDetail;
    private Long idBusiness;
    private Boolean indRepeatMonth;
    private Boolean indAceptTerms;
    private Boolean indProgramationExperience;
    private Boolean indSchedule;
    private Date scheduleDate;
    private Long idCategory;
    private String title;
    private String descripcion;
    private double cost;
    private Long guestCustomer;
    private Boolean limitGuestCustomer;
    private Long memberGuestCustomer;
    private Time startTime;
    private Time endTime;
    private Integer idStatus;

}
