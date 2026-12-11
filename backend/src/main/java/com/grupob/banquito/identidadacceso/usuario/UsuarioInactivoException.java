package com.grupob.banquito.identidadacceso.usuario;

public class UsuarioInactivoException extends RuntimeException {

    public UsuarioInactivoException(String cedula) {
        super("El usuario con la cédula " + cedula + " está inactivo.");
    }
}
