package com.grupob.banquito.identidadacceso.usuario;

public record UsuarioValidado(
        String cedula,
        String nombre,
        String rol,
        String nombreRol,
        boolean activo) {
}
