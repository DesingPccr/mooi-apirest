package com.mooi.service.rewards.exception;

import com.mooi.service.rewards.util.ErrorGenericDto;
import com.mooi.service.rewards.util.enums.EnumMensajeApi;
import com.mooi.service.rewards.util.enums.EnumNivelErrorApi;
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
public class RewardsException extends Exception{
    @Serial
    private static final long serialVersionUID = -1630790456719450665L;

    private HttpStatus status;
    private EnumNivelErrorApi nivel;
    private EnumMensajeApi mensaje;
    private List<ErrorGenericDto> fieldErrors;

    public RewardsException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje) {
        super();
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
    }

    public RewardsException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje, List<ErrorGenericDto> fieldErrors) {
        super();
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
        this.fieldErrors = fieldErrors;
    }

    public RewardsException(HttpStatus status, EnumNivelErrorApi nivel, EnumMensajeApi mensaje, Throwable ex) {
        super(ex);
        this.status = status;
        this.nivel = nivel;
        this.mensaje = mensaje;
    }

}
