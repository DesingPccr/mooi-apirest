package com.mooi.service.experiences.request;


import com.mooi.service.experiences.dto.ExperienceBranchDto;
import com.mooi.service.experiences.dto.ExperienceDetailDto;
import com.mooi.service.experiences.dto.ExperienceKeyDto;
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
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ExperiencesRequest extends ExperienceKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -8542255274716141359L;

    private List<ExperienceBranchDto> experiencesBranch;
    private BigInteger idBusiness;
    private Integer idStatus;
    private Boolean indRepeatMounthly;
    private Boolean indAcceptTerms;
    private Boolean indProgramationExperience;
    private Date dateProgramationExperience;

    private ExperienceDetailDto experienceDetailDto;

}
