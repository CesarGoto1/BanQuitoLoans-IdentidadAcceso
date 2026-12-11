package com.grupob.banquito.identidadacceso.usuario.internal;

public class UsuarioNoModificableException extends RuntimeException {

    public UsuarioNoModificableException(String mensaje) {
        super(mensaje);
    }
}
