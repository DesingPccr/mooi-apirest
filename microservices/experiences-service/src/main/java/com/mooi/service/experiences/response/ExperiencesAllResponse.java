package com.mooi.service.experiences.response;

import com.mooi.service.experiences.dto.ExperienceAllDto;
import com.mooi.service.experiences.dto.ExperiencesConfigDayDetailDto;
import com.mooi.service.experiences.dto.ExperiencesConfigDayDto;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class ExperiencesAllResponse extends ExperienceAllDto {
    @Serial
    private static final long serialVersionUID = -5731474612152570063L;

    private List<ExperiencesConfigDayDetailDto> experiencesConfigDayDto;

    @Builder(builderMethodName = "experiencesAllResponse")
    public ExperiencesAllResponse(Long idExperience, String title, String descripcion, Long idExperieceDetail, Long idBranch,
                                  Boolean indRepeatMonth, Boolean indAceptTerms, Boolean indProgramationExperience, Boolean indSchedule,
                                  Date scheduleDate, Long idCategory, Double cost, Long guestCustomer, Boolean limitGuestCustomer,
                                  Long memberGuestCustomer, Time startTime, Time endTime, List<ExperiencesConfigDayDetailDto> experiencesConfigDayDto) {

        super(idExperience, idExperieceDetail, idBranch, indRepeatMonth, indAceptTerms, indProgramationExperience, indSchedule,
             scheduleDate, idCategory, title, descripcion, cost, guestCustomer, limitGuestCustomer, memberGuestCustomer, startTime, endTime);
        this.experiencesConfigDayDto = experiencesConfigDayDto;
    }

}
