package com.finflow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PasswordIncorrectoException extends FinFlowException {
    public PasswordIncorrectoException() {
        super("La contraseña actual es incorrecta");
    }
}
