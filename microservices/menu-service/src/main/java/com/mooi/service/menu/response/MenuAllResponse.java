package com.mooi.service.menu.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.menu.dto.MenuAllDto;
import com.mooi.service.menu.dto.MenuConfigDayDetailDto;
import com.mooi.service.menu.dto.MenuConfigIngredients;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MenuAllResponse extends MenuAllDto {
    @Serial
    private static final long serialVersionUID = -5731474612152570063L;

    private BigInteger idMenudish;
    private BigInteger idBusiness;
    private BigInteger idStatus;
    private String status;
    private BigInteger idMenuDishDetail;
    private String titleMenuDish;
    private String descMenuDish;
    private Boolean indSchedule;
    private Date scheduleDate;
    private Double price;
    private Time startTime;
    private Time endTime;
    private Integer preparationTime;
    private Integer numberPeople;
    private Integer calories;
    private List<MenuConfigDayDetailDto> experiencesConfigDayDto;
    private MenuConfigIngredients menuConfigIngredients;


    @Builder(builderMethodName = "menuAllResponse")
    public MenuAllResponse(BigInteger id, BigInteger idMenuDish, BigInteger idBusiness, BigInteger idStatus, String status, BigInteger idMenuDishDetail,
                           String titleMenuDish, String descMenuDish, Boolean indSchedule, Date scheduleDate,
                           Double price, Time startTime, Time endTime, Integer preparationTime, Integer numberPeople,
                           Integer calories, List<MenuConfigDayDetailDto> experiencesConfigDayDto,
                           MenuConfigIngredients menuConfigIngredients) {
        super(id);
        this.idMenudish = idMenuDish;
        this.idBusiness = idBusiness;
        this.idStatus = idStatus;
        this.status = status;
        this.idMenuDishDetail = idMenuDishDetail;
        this.titleMenuDish = titleMenuDish;
        this.descMenuDish = descMenuDish;
        this.indSchedule = indSchedule;
        this.scheduleDate = scheduleDate;
        this.price = price;
        this.startTime = startTime;
        this.endTime = endTime;
        this.preparationTime = preparationTime;
        this.numberPeople = numberPeople;
        this.calories = calories;
        this.experiencesConfigDayDto = experiencesConfigDayDto;
        this.menuConfigIngredients = menuConfigIngredients;
    }

}
