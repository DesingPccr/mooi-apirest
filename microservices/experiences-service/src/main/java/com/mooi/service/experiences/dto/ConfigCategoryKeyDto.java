package com.mooi.service.experiences.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ConfigCategoryKeyDto extends ConfigDayKeyDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 9169629472590385882L;

    public ConfigCategoryKeyDto(Long id, String description, Boolean active) {
        super(id,description,active);
    }

}
