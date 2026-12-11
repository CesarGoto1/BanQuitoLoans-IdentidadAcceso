package com.grupob.banquito.identidadacceso.usuario.internal;

import java.time.OffsetDateTime;

public record RespuestaUsuario(
        String cedula,
        String nombre,
        String rol,
        String nombreRol,
        Boolean activo,
        OffsetDateTime fechaCreacion,
        OffsetDateTime fechaModificacion) {

    static RespuestaUsuario desde(Usuario usuario) {
        return new RespuestaUsuario(
                usuario.getCedula(),
                usuario.getNombre(),
                usuario.getRol().getCodigo(),
                usuario.getRol().getNombre(),
                usuario.getActivo(),
                usuario.getFechaCreacion(),
                usuario.getFechaModificacion());
    }
}
