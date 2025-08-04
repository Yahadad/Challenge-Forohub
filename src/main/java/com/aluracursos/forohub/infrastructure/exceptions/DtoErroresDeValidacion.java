package com.aluracursos.forohub.infrastructure.exceptions;

import org.springframework.validation.FieldError;

public record DtoErroresDeValidacion(String campo, String mensaje) {

    public DtoErroresDeValidacion(FieldError error) {
        this(
                error.getField(),
                error.getDefaultMessage()
        );
    }

}