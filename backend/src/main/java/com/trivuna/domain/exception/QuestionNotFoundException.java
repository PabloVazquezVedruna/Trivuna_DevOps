package com.trivuna.domain.exception;

public class QuestionNotFoundException extends RuntimeException {
    public QuestionNotFoundException(String message) {
        super(message);
    }

    public QuestionNotFoundException(Long id) {
        super("Pregunta no encontrada con ID: " + id);
    }
}
