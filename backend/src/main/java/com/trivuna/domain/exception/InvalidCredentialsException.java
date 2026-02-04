package com.trivuna.domain.exception;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("Email o contraseña inválidos");
    }

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
