package com.grupob.banquito.identidadacceso.usuario;

public interface UsuarioService {

    UsuarioValidado validar(String cedula);

    UsuarioValidado autenticar(String cedula);
}
