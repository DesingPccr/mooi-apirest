package com.mooi.service.experiences.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;


@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class ConfigDayKeyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = -729948037966863164L;

    private Long id;
    private String description;
    private Boolean active;
}
