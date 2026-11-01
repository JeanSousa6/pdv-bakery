package io.github.js.point_of_sale.infra.handlers;


import io.github.js.point_of_sale.common.exceptions.RegisterNotFoundException;
import io.github.js.point_of_sale.common.exceptions.ValidationException;
import io.github.js.point_of_sale.common.validation.InvalidData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException e){
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var body = Map.of(
                "timestamp" , LocalDateTime.now(),
                "status" , status.value(),
                "error" , e.getMessage(),
                "invalid data" , e.getInvalidData()
                );
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        var invalidData = e.getFieldErrors()
                .stream()
                .map(fieldError ->
                        new InvalidData(fieldError.getDefaultMessage()))
                .toList();

        var status = HttpStatus.UNPROCESSABLE_CONTENT;

        var body = Map.of(
                "timestamp" , LocalDateTime.now(),
                "status" , status.value(),
                "error" , e.getMessage(),
                "invalid data" , invalidData
        );
        return ResponseEntity.status(status).body(body);
    }


    @ExceptionHandler(RegisterNotFoundException.class)
    public ResponseEntity<?> handleRegisterNotFound(RegisterNotFoundException e){
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body(Map.of(
                      "timestamp" , LocalDateTime.now(),
                      "status" , HttpStatus.NOT_FOUND.value(),
                      "error" , e.getMessage()
              ));
    }


}
