package com.mooi.service.business.exceptions;

import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(DataIntegrityViolationException ex, HttpServletRequest request) {
        String message = "Conflicto de datos. Ya existe un registro con los mismos valores únicos.";

        Throwable rootCause = ex.getRootCause();
        if (ex.getCause() instanceof org.hibernate.exception.ConstraintViolationException && rootCause != null) {

            String rootMsg = rootCause.getMessage();

            // Negocio: documento de identidad único en businesses
            if (rootMsg.contains("businesses_identity_document_key")) {
                message = "El Registro Federal de Contribuyente ya está registrado.";
            } else if (rootMsg.contains("permissions_name_key")) {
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

        ApiResponse<Void> body = new ApiResponse<>(
                false,
                message,
                null,
                request.getRequestURI(),
                HttpStatus.CONFLICT.value()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}
