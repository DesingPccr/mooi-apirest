package com.mooi.service.experiences.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceConfigImageDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 5920156173361995474L;

    private BigInteger id;
    private BigInteger idMaster;
    private BigInteger idMasterDetail;
    private BigInteger idExperienceDetail;
    private Boolean active;
    private byte[] image;

}
