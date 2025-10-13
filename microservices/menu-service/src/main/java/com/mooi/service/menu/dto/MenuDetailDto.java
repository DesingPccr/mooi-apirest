package com.mooi.service.menu.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mooi.service.menu.util.DateDeserializer;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MenuDetailDto extends MenuKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 4019986076757048549L;

    private Boolean isProgramation;

    @JsonDeserialize(using = DateDeserializer.class)
    private Date scheduleDate;

    private Long price;

    private BigInteger idTypeDish;

    private BigInteger idTypeDishCategory;

    private Integer preparationTime;

    private Integer numberPeople;

    private Integer numberCalories;

    @NotNull(message = "La hora de inicio es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String startTime;

    @NotNull(message = "La hora de fin es requerida")
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$",
            message = "El formato de la hora debe ser HH:MM en formato 24 horas")
    private String endTime;

    private List<MenuConfigDayDetailDto> menuConfigDayDto;

    private List<MenuConfigIngredients> menuConfigIngredients;

}
