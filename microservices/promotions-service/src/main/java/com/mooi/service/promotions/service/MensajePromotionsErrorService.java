package com.mooi.service.promotions.service;

import com.mooi.service.promotions.util.enums.EnumMensajeApi;
import com.mooi.service.promotions.util.response.PromotionsErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.util.List;

@Service("MensajePromotionsErrorService")
public class MensajePromotionsErrorService{
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());


    public PromotionsErrorResponse obtener(HttpStatus status, EnumMensajeApi enumMensaje) {
        PromotionsErrorResponse errorResponse = new PromotionsErrorResponse();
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


    public PromotionsErrorResponse obtenerWithFields(HttpStatus status, EnumMensajeApi enumMensaje, List<Error> fieldErrors) {
        PromotionsErrorResponse error = this.obtener(status, enumMensaje);
        return error;
    }

}
