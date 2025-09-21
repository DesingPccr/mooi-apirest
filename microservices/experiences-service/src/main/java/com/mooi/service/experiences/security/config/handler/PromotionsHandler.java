package com.mooi.service.experiences.security.config.handler;

import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.response.ExperiencesErrorResponse;
import com.mooi.service.experiences.service.MensajeExperiencesErrorService;
import com.mooi.service.experiences.util.ErrorGenericDto;
import com.mooi.service.experiences.util.enums.EnumMensajeApi;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;

@ControllerAdvice(annotations = RestController.class)
public class PromotionsHandler extends ResponseEntityExceptionHandler {

    @Autowired
    @Qualifier("MensajeExperiencesErrorService")
    private MensajeExperiencesErrorService errorMensajeService;

    @ExceptionHandler(ConstraintViolationException.class)
    public final ResponseEntity<Object> handleAllConstraintViolationExceptions(ConstraintViolationException ex, WebRequest request) {
        logger.error("handleAllConstraintViolationExceptions :: {}",ex);
        ExperiencesErrorResponse error = errorMensajeService.obtener(HttpStatus.BAD_REQUEST, EnumMensajeApi.MOOIAPI01);
        for (ConstraintViolation<?> v : ex.getConstraintViolations()) {
            error.getErrores().add(new ErrorGenericDto(v.getPropertyPath().toString(), v.getMessage()));
        }
        return ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
                                                                  HttpHeaders headers, HttpStatus status, WebRequest request) {

        logger.error("handleHttpMessageNotReadable :: {}",ex);
        ExperiencesErrorResponse error = errorMensajeService.obtener(HttpStatus.BAD_REQUEST, EnumMensajeApi.MOOIAPI01);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

    @ExceptionHandler(ExperiencesException.class)
    public final ResponseEntity<Object> handleResponseStatusExceptions(ExperiencesException ex) {
        logger.error("handleResponseStatusExceptions :: {}",ex);
        ExperiencesErrorResponse response = errorMensajeService.obtener(ex.getStatus(), ex.getMensaje());
        response.setErrores(ex.getFieldErrors());
        return ResponseEntity
                .status(ex.getStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers, HttpStatus status, WebRequest request) {
        logger.error("handleMethodArgumentNotValid :: {}",ex);
        BindingResult result = ex.getBindingResult();
        ExperiencesErrorResponse error = errorMensajeService.obtener(HttpStatus.BAD_REQUEST, EnumMensajeApi.MOOIAPI01);
        if (result.hasFieldErrors()) {
            error = processFieldErrors(result.getFieldErrors(), error);
        }else if(result.hasGlobalErrors()) {
            processObjectErrors(result.getGlobalErrors(), error);
        }
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

    /**
     * Format of the object that contains the result of the validations
     * @param fieldErrors
     * @return Object with validations analysis
     */
    private ExperiencesErrorResponse processFieldErrors(List<FieldError> fieldErrors, ExperiencesErrorResponse error) {
        for (FieldError fieldError : fieldErrors) {
            error.getErrores().add(new ErrorGenericDto(fieldError.getField(), fieldError.getDefaultMessage()));
        }
        return error;
    }

    /**
     * Format of the object that contains the result of the validations
     * @param fieldErrors
     * @param error
     * @return
     */
    private ExperiencesErrorResponse processObjectErrors(List<org.springframework.validation.ObjectError> fieldErrors, ExperiencesErrorResponse error) {
        for (org.springframework.validation.ObjectError fieldError : fieldErrors) {
            error.getErrores().add(new ErrorGenericDto(fieldError.getObjectName(), fieldError.getDefaultMessage()));
        }
        return error;
    }

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request) {
        logger.error("handleAllExceptions :: {}",ex);
        ExperiencesErrorResponse error = new ExperiencesErrorResponse();
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }
}

