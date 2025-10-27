package com.mooi.service.rewards.util.enums;

import com.mooi.service.rewards.response.RewardsErrorResponse;
import com.mooi.service.rewards.util.ErrorGenericDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Optional;

@AllArgsConstructor
@Getter
public enum EnumMensajeApi {

    MOOIAPI00("MOOI-API-00", "No es posible realizar la petición.","Revisar petición con parametos enviados.","Los valores no son correctos."),
    MOOIAPI01("MOOI-API-01", "Los campos enviados en la solicitud no son correctos.","Revisar petición.","Los valores no son correctos."),
    MOOIAPI03("MOOI-API-03", "No pudo procesar la petición.","Contacte al administrador error en consistencias de datos.","No se pueden encontrar registros asociados al id."),
    MOOIAPI04("MOOI-API-04", "No pudo procesar la actualización de la petición.","Contacte al administrador error en consistencias de datos.","No se puede actualizar la recompensa."),
    MOOIAPI05("MOOI-API-05", "No pudo procesar la eliminación de la petición.","Contacte al administrador error en consistencias de datos.","No se puede eliminar la recompensa."),
    MOOIAPI06("MOOI-API-06", "No pudo procesar la consulta de la petición.","Contacte al administrador error en consistencias de datos.","No se puede consultar la recompensa."),
    MOOIAPI07("MOOI-API-07", "No pudo procesar la actualización de la petición.","Contacte al administrador error en consistencias de datos.","No se puede inactivar la recompensa."),
    MOOIAPI08("MOOI-API-08", "No pudo procesar la consulta de la petición.","Error en consultar configuraciones.","No se puede consultar dias configurados."),
    MOOIAPI09("MOOI-API-09", "No pudo procesar la consulta de la petición.","Error en consultar categorias.","No se puede consultar catalogos configurados."),
    MOOIAPI10("MOOI-API-10", "No pudo procesar la consulta de la petición.","Error en consultar categorias.","No se puede consultar branches configurados."),
    ;

    private final String value;
    private final String descripcion;
    private final String solucion;
    private final String origen;

    /**
     *
     * @param enumMensaje
     * @param status
     * @return
     */
    public static RewardsErrorResponse findByKeyError(EnumMensajeApi enumMensaje, HttpStatus status){
        Optional<RewardsErrorResponse> errorResponse;
        errorResponse =  EnumSet.allOf(EnumMensajeApi.class)
                .stream()
                .filter(elemen-> elemen.getValue().equals(enumMensaje.getValue()))
                .findFirst()
                .map(erros -> {
                    return RewardsErrorResponse.builder()
                            .id(enumMensaje.getValue())
                            .status(status.value())
                            .mensaje(erros.getDescripcion())
                            .solucion(erros.getSolucion())
                            .origen(erros.getOrigen())
                            .errores(new ArrayList<ErrorGenericDto>())
                            .build();
                });

        return errorResponse.orElseGet(() -> RewardsErrorResponse.builder()
                .id(MOOIAPI00.getValue())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .mensaje(MOOIAPI00.getDescripcion())
                .solucion(MOOIAPI00.getSolucion())
                .origen(MOOIAPI00.getOrigen())
                .errores(new ArrayList<ErrorGenericDto>())
                .build());
    }

}
