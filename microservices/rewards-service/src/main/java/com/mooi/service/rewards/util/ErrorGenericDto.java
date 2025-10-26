package com.mooi.service.rewards.util;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@ToString
@EqualsAndHashCode
@JsonPropertyOrder(value = {"campo", "descripcion"})
@AllArgsConstructor
@NoArgsConstructor
public class ErrorGenericDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -1014069959466107507L;

    private String campo;
    private String descripcion;

}
