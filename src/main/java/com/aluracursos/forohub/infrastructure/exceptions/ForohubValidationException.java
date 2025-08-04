package com.aluracursos.forohub.infrastructure.exceptions;

public class ForohubValidationException extends RuntimeException {

    public ForohubValidationException(String mensaje) {
        super(mensaje);
    }

}