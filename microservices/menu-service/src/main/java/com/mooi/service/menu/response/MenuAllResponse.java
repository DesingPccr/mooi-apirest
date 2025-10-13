package com.mooi.service.menu.response;

import com.mooi.service.menu.dto.MenuAllDto;
import com.mooi.service.menu.dto.MenuConfigDayDetailDto;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class MenuAllResponse extends MenuAllDto {
    @Serial
    private static final long serialVersionUID = -5731474612152570063L;

    private List<MenuConfigDayDetailDto> experiencesConfigDayDto;

    @Builder(builderMethodName = "experiencesAllResponse")
    public MenuAllResponse(Long idExperience, String title, String descripcion, Long idExperieceDetail, Long idBranch,
                           Boolean indRepeatMonth, Boolean indAceptTerms, Boolean indProgramationExperience, Boolean indSchedule,
                           Date scheduleDate, Long idCategory, Double cost, Long guestCustomer, Boolean limitGuestCustomer,
                           Long memberGuestCustomer, Time startTime, Time endTime, List<MenuConfigDayDetailDto> experiencesConfigDayDto, Integer idStatus) {

        super();
        this.experiencesConfigDayDto = experiencesConfigDayDto;
    }

}
