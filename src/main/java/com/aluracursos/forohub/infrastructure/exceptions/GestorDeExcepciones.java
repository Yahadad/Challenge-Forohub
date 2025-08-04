package com.aluracursos.forohub.infrastructure.exceptions;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GestorDeExcepciones {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    // 400 BAD REQUEST
    public ResponseEntity<List<DtoErroresDeValidacion>>
    gestionarError400(MethodArgumentNotValidException exception) {

        List<FieldError> errores = exception.getFieldErrors();

        return ResponseEntity
                .badRequest()
                .body(errores.stream()
                        .map(fieldError -> new DtoErroresDeValidacion(fieldError))
                        .toList());
    }

    @ExceptionHandler(ForohubValidationException.class)
    // 400 BAD REQUEST
    public ResponseEntity<String>
    gestionarForohubValidationExcpetion(ForohubValidationException exception) {

        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(EntityNotFoundException.class)
    // 404 NOT FOUND
    public ResponseEntity gestionarError404() {

        return ResponseEntity.notFound().build();
    }

}