package com.mooi.service.experiences.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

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
    private Boolean active;
    private byte[] image;

}
