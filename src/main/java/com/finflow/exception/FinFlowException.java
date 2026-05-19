package com.finflow.exception;

/**
 * Excepción base del dominio FinFlow.
 * Todas las excepciones de negocio extienden esta clase (U11 §5.4).
 * Permite capturarlas en bloque en el GlobalExceptionHandler si es necesario.
 */
public abstract class FinFlowException extends RuntimeException {
    protected FinFlowException(String mensaje) {
        super(mensaje);
    }
}
