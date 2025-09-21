package com.mooi.service.experiences.util;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@ToString
@EqualsAndHashCode
@JsonPropertyOrder(value = {"campo", "descripcion"})
@AllArgsConstructor
@NoArgsConstructor
public class ErrorGenericDto implements Serializable {

    private static final long serialVersionUID = -1690807319008663298L;

    private String campo;
    private String descripcion;

}
