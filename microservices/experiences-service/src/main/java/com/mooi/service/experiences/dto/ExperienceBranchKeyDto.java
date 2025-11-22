package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceBranchKeyDto implements Serializable {

    private Long idExperience;
}
