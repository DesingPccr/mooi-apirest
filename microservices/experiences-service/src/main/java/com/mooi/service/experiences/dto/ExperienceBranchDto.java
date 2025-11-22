package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ExperienceBranchDto extends ExperienceBranchKeyDto {

    private Long idBranch;
    private Boolean indActive;

    public ExperienceBranchDto(Long idBranch, Boolean indActive, Long idExperience) {
        super(idExperience);
        this.idBranch = idBranch;
        this.indActive = indActive;
    }
}
