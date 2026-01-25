package com.retail.core.common.exception;

import com.retail.core.common.model.AlertModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<List<AlertModel>> handleValidationException(
            ValidationException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getAlerts());
    }

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<AlertModel> handleServiceException(
            ServiceException ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ex.getAlert());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AlertModel> handleGenericException(Exception ex) {

        AlertModel alert = AlertModel.builder()
                .alertType(com.retail.core.common.model.AlertType.ERROR)
                .message("Unexpected error occurred")
                .messageCode("GEN_001")
                .build();

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(alert);
    }
}
