package com.mooi.service.experiences.response;

import com.mooi.service.experiences.dto.ExperienceAllDto;
import com.mooi.service.experiences.dto.ExperienceKeyDto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.io.Serial;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class ExperiencesAllResponse extends ExperienceAllDto {
    @Serial
    private static final long serialVersionUID = -5731474612152570063L;

    // Constructor sin argumentos necesario para la deserialización
    public ExperiencesAllResponse() {
        super();
    }

    // Constructor para el builder
    protected ExperiencesAllResponse(ExperiencesAllResponseBuilder<?, ?> b) {
        super(b);
    }

    public static ExperiencesAllResponse fromExperience(ExperienceAllDto dto) {
        return ExperiencesAllResponse.builder()
                .title(dto.getTitle())
                .descripcion(dto.getDescripcion())
                // Agrega aquí los demás campos de ExperienceAllDto que necesites
                .idExperieceDetail(dto.getIdExperieceDetail())
                .idBranch(dto.getIdBranch())
                .indRepeatMonth(dto.getIndRepeatMonth())
                .indAceptTerms(dto.getIndAceptTerms())
                .indProgramationExperience(dto.getIndProgramationExperience())
                .indSchedule(dto.getIndSchedule())
                .scheduleDate(dto.getScheduleDate())
                .idCategory(dto.getIdCategory())
                .cost(dto.getCost())
                .guestCustomer(dto.getGuestCustomer())
                .limitGuestCustomer(dto.getLimitGuestCustomer())
                .memberGuestCustomer(dto.getMemberGuestCustomer())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .build();
    }
}
