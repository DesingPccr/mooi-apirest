package com.mooi.service.menu.dto;


import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class MenuDishDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -6631843608892877678L;

    private Long idMenuDish;
    private Long idBusiness;
    private Integer idStatus;
    private String status;
    private Long idMenuDishDetail;
    private String titleMenuDish;
    private String descMenuDish;
    private Boolean indSchedule;
    private Date scheduleDate;
    private double price;
    private Time startTime;
    private Time endTime;
    private Integer preparationTime;
    private Integer numberPeople;
    private Integer calories;

}