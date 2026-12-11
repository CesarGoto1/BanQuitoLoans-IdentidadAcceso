package com.grupob.banquito.identidadacceso.sesion.internal;

import com.grupob.banquito.identidadacceso.usuario.UsuarioValidado;

public record RespuestaSesion(
        String cedula,
        String nombre,
        String rol,
        String nombreRol) {

    static RespuestaSesion desde(UsuarioValidado usuario) {
        return new RespuestaSesion(usuario.cedula(), usuario.nombre(), usuario.rol(), usuario.nombreRol());
    }
}
