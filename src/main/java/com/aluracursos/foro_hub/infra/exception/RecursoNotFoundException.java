package com.aluracursos.foro_hub.infra.exception;

public class RecursoNotFoundException extends RuntimeException {
    public RecursoNotFoundException(String message) {
        super(message);
    }
}
