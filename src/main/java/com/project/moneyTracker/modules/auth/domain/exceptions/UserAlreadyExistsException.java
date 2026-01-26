package com.project.moneyTracker.modules.auth.domain.exceptions;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String email) {
        super("El correo electrónico " + email + " ya está registrado en el sistema.");
    }
}
