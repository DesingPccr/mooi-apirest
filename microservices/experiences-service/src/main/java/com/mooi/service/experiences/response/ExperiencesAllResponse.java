package com.mooi.service.experiences.response;

import com.mooi.service.experiences.dto.ExperienceAllDto;
import com.mooi.service.experiences.dto.ExperienceBranchDto;
import com.mooi.service.experiences.dto.ExperiencesConfigDayDetailDto;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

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

    private List<ExperienceBranchDto> experiencesBranch;

    @Builder(builderMethodName = "experiencesAllResponse")
    public ExperiencesAllResponse(Long idExperience, String title, String descripcion, Long idExperieceDetail, Long idBusiness,
                                  Boolean indRepeatMonth, Boolean indAceptTerms, Boolean indProgramationExperience, Boolean indSchedule,
                                  Date scheduleDate, Long idCategory, Double cost, Long guestCustomer, Boolean limitGuestCustomer,
                                  Long memberGuestCustomer, Time startTime, Time endTime, List<ExperiencesConfigDayDetailDto> experiencesConfigDayDto, Integer idStatus,
                                  List<ExperienceBranchDto> experiencesBranch) {

        super(idExperience, idExperieceDetail, idBusiness, indRepeatMonth, indAceptTerms, indProgramationExperience, indSchedule,
             scheduleDate, idCategory, title, descripcion, cost, guestCustomer, limitGuestCustomer, memberGuestCustomer, startTime, endTime, idStatus);
        this.experiencesConfigDayDto = experiencesConfigDayDto;
        this.experiencesBranch = experiencesBranch;
    }

}
