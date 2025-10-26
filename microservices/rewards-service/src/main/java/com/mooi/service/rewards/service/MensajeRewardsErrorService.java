package com.mooi.service.rewards.service;

import com.mooi.service.rewards.response.RewardsErrorResponse;
import com.mooi.service.rewards.util.enums.EnumMensajeApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.util.List;

@Service("MensajeRewardsErrorService")
public class MensajeRewardsErrorService {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());


    public RewardsErrorResponse obtener(HttpStatus status, EnumMensajeApi enumMensaje) {
        RewardsErrorResponse errorResponse = new RewardsErrorResponse();
        try {
            if (enumMensaje == null) {
                logger.info("obtener():: Se crea respuesta por default");
                enumMensaje = EnumMensajeApi.MOOIAPI00;
            }
            errorResponse = EnumMensajeApi.findByKeyError(enumMensaje, HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            logger.error("obtener():: error al obtener los mensajes de error:: {}", ex.getLocalizedMessage());
        }
        return errorResponse;
    }


    public RewardsErrorResponse obtenerWithFields(HttpStatus status, EnumMensajeApi enumMensaje, List<Error> fieldErrors) {
        return this.obtener(status, enumMensaje);
    }

}
