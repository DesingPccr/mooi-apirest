package com.mooi.service.menu.exception;

import com.mooi.service.menu.util.ErrorGenericDto;
import com.mooi.service.menu.util.enums.EnumMensajeApi;
import com.mooi.service.menu.util.enums.EnumNivelErrorApi;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.http.HttpStatus;

import java.io.Serial;
import java.util.List;

@Data
@ToString
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class MenuException extends Exception{
    @Serial
    private static final long serialVersionUID = -1630790456719450665L;

    private HttpStatus status;
    private EnumNivelErrorApi nivel;
    private EnumMensajeApi mensaje;
    private List<ErrorGenericDto> fieldErrors;

    public MenuException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje) {
        super();
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
    }

    public MenuException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje, List<ErrorGenericDto> fieldErrors) {
        super();
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
        this.fieldErrors = fieldErrors;
    }

    public MenuException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje, Throwable ex) {
        super(ex);
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
    }

}
