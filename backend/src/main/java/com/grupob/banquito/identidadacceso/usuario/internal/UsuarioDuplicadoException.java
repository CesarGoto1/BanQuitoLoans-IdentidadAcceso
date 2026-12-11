package com.grupob.banquito.identidadacceso.usuario.internal;

public class UsuarioDuplicadoException extends RuntimeException {

    public UsuarioDuplicadoException(String cedula) {
        super("Ya existe un usuario con la cédula " + cedula + ".");
    }
}
