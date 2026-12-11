package com.grupob.banquito.identidadacceso.usuario;

public class CedulaInvalidaException extends RuntimeException {

    public CedulaInvalidaException() {
        super("La cédula debe tener 10 dígitos.");
    }
}
