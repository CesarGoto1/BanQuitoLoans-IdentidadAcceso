package com.grupob.banquito.identidadacceso.usuario.internal;

public class RolNoEncontradoException extends RuntimeException {

    public RolNoEncontradoException(String codigo) {
        super("No existe el rol " + codigo + ".");
    }
}
