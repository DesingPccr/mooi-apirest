package com.mooi.service.experiences.request;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigInteger;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode
@AllArgsConstructor
public class ExperienceInactiveRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -3481268932828553074L;

    private BigInteger idStatus;
    private BigInteger idExperience;
}
