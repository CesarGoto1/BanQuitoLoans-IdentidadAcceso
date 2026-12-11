package com.grupob.banquito.identidadacceso.usuario.internal;

public record RespuestaRol(
        String codigo,
        String nombre,
        Boolean activo) {

    static RespuestaRol desde(Rol rol) {
        return new RespuestaRol(rol.getCodigo(), rol.getNombre(), rol.getActivo());
    }
}
