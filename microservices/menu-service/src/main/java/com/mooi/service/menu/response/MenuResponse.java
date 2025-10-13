package com.mooi.service.menu.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.menu.dto.MenuKeyDto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;

@Data
@SuperBuilder
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class MenuResponse extends MenuKeyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = -58855551336804122L;

}
