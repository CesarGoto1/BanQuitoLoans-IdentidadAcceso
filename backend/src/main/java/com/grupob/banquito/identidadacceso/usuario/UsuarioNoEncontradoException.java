package com.grupob.banquito.identidadacceso.usuario;

public class UsuarioNoEncontradoException extends RuntimeException {

    public UsuarioNoEncontradoException(String cedula) {
        super("No existe un usuario registrado con la cédula " + cedula + ".");
    }
}
