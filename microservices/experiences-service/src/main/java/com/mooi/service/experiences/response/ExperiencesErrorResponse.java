package com.mooi.service.experiences.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.mooi.service.experiences.util.ErrorGenericDto;
import com.mooi.service.experiences.util.enums.EnumMensajeApi;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder(value = {"status","id", "origen","mensaje","solucion", "errores"})
public class ExperiencesErrorResponse implements Serializable {

    private static final long serialVersionUID = -3658218083430823912L;

    private String id;

    private int status;

    private String mensaje;

    private String solucion;

    private String origen;

    private List<ErrorGenericDto> errores;

    /**
     * contructor por default
     * sss
     */
    public ExperiencesErrorResponse() {
        this.id = "MOOI-API";
        this.status = HttpStatus.INTERNAL_SERVER_ERROR.value();
        this.mensaje = EnumMensajeApi.MOOIAPI00.getDescripcion();
        this.solucion = EnumMensajeApi.MOOIAPI00.getSolucion();
        this.origen = EnumMensajeApi.MOOIAPI00.getOrigen();
        this.errores = new ArrayList<>();
    }

    /**
     *
     * @param id
     * @param status
     * @param mensaje
     * @param solucion
     * @param origen
     */
    public ExperiencesErrorResponse(String id, int status, String mensaje, String solucion, String origen) {
        this.id = id;
        this.status = status;
        this.mensaje = mensaje;
        this.solucion = solucion;
        this.origen = origen;
        this.errores = new ArrayList<>();
    }

    /**
     *
     * @param id
     * @param status
     * @param mensaje
     * @param solucion
     * @param origen
     * @param errores
     */
    public ExperiencesErrorResponse(String id, int status, String mensaje, String solucion, String origen, List<ErrorGenericDto> errores) {
        this.id = id;
        this.status = status;
        this.mensaje = mensaje;
        this.solucion = solucion;
        this.origen = origen;
        this.errores = errores;
    }

}