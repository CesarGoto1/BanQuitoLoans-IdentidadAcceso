package com.grupob.banquito.identidadacceso.usuario.internal;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GestionUsuarioService {

    RespuestaUsuario registrar(PeticionRegistrarUsuario peticion, String usuario);

    RespuestaUsuario actualizar(String cedula, PeticionActualizarUsuario peticion, String usuario);

    RespuestaUsuario obtener(String cedula);

    Page<RespuestaUsuario> listar(String rol, Pageable paginacion);

    List<RespuestaRol> listarRoles();
}
