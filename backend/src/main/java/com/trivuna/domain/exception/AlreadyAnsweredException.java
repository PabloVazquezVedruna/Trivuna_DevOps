package com.trivuna.domain.exception;

public class AlreadyAnsweredException extends RuntimeException {
    public AlreadyAnsweredException() {
        super("Esta pregunta ya ha sido respondida");
    }

    public AlreadyAnsweredException(Long questionId) {
        super("La pregunta con ID " + questionId + " ya ha sido respondida");
    }
}
