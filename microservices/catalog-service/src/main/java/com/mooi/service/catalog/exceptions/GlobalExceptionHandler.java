package com.mooi.service.catalog.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String message = "Conflicto de datos. Es posible que ya exista un registro con los mismos valores únicos.";

        Throwable rootCause = ex.getRootCause();
        if (ex.getCause() instanceof org.hibernate.exception.ConstraintViolationException && rootCause != null) {

            String rootMsg = rootCause.getMessage();

            if (rootMsg.contains("permissions_name_key")) {
                message = "Ya existe un permiso con el mismo nombre.";
            } else if (rootMsg.contains("roles_name_key")) {
                message = "Ya existe un rol con el mismo nombre.";
            } else if (rootMsg.contains("users_email_key")) {
                message = "Ya existe un usuario con el mismo correo electrónico.";
            } else if (rootMsg.contains("users_username_key")) {
                message = "Ya existe un usuario con el mismo nombre de usuario.";
            } else if (rootMsg.contains("\"null value in column \\\"guid\\\"\"")) {
                message = "El campo 'guid' es obligatorio.";
            } else if (rootMsg.contains("value too long for type character varying")) {
                message = "Uno de los campos supera la longitud permitida por la base de datos.";
            }

            logger.error(message, rootCause);
            logger.error(rootMsg);
        }

        logger.error(ex.getMessage(), ex);

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Conflict");
        errorResponse.put("message", message);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }
}

//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
//
//    @ExceptionHandler(DataIntegrityViolationException.class)
//    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
//        String message = "Conflicto de datos. Es posible que ya exista un registro con los mismos valores únicos.";
//
//        if (ex.getCause() instanceof org.hibernate.exception.ConstraintViolationException) {
//
//            Throwable rootCause = ex.getRootCause();
//            if (rootCause != null && rootCause.getMessage().contains("permissions_name_key")) {
//                message = "Ya existe un permiso con el mismo nombre.";
//            } else if (rootCause != null && rootCause.getMessage().contains("roles_name_key")) {
//                message = "Ya existe un rol con el mismo nombre.";
//            } else if (rootCause != null && rootCause.getMessage().contains("users_email_key")) {
//                message = "Ya existe un usuario con el mismo correo electrónico.";
//            } else if (rootCause != null && rootCause.getMessage().contains("users_username_key")) {
//                message = "Ya existe un usuario con el mismo nombre de usuario.";
//            } else if (rootCause != null && rootCause.getMessage().contains("\"null value in column \\\"guid\\\"\"")) {
//                message = "El campo 'guid' es obligatorio.";
//            } else if (rootMsg.contains("value too long for type character varying")) {
//                message = "Uno de los campos supera la longitud permitida por la base de datos.";
//            }
//
//            logger.error(message, rootCause);
//            logger.error(rootCause.getMessage());
//
//        }
//        logger.error(ex.getMessage(), ex);
//
//        Map<String, String> errorResponse = new HashMap<>();
//        errorResponse.put("error", "Conflict");
//        errorResponse.put("message", message);
//
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
//    }
//
//    // Puedes añadir otros handlers si lo necesitas
//}
