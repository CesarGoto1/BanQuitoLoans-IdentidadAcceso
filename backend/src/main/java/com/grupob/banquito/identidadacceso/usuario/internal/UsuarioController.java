package com.grupob.banquito.identidadacceso.usuario.internal;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Usuarios", description = "Administración de usuarios y roles por el analista")
@RestController
@RequestMapping("/api/analista")
public class UsuarioController {

    private final GestionUsuarioService gestionUsuarioService;

    public UsuarioController(GestionUsuarioService gestionUsuarioService) {
        this.gestionUsuarioService = gestionUsuarioService;
    }

    @Operation(summary = "Lista los roles disponibles")
    @GetMapping("/roles")
    public List<RespuestaRol> listarRoles() {
        return gestionUsuarioService.listarRoles();
    }

    @Operation(summary = "Lista los usuarios, opcionalmente filtrados por rol")
    @GetMapping("/usuarios")
    public Page<RespuestaUsuario> listar(@RequestParam(required = false) String rol, Pageable paginacion) {
        return gestionUsuarioService.listar(rol, paginacion);
    }

    @Operation(summary = "Obtiene un usuario por su cédula")
    @GetMapping("/usuarios/{cedula}")
    public RespuestaUsuario obtener(@PathVariable String cedula) {
        return gestionUsuarioService.obtener(cedula);
    }

    @Operation(summary = "Registra un usuario con su rol")
    @PostMapping("/usuarios")
    @ResponseStatus(HttpStatus.CREATED)
    public RespuestaUsuario registrar(
            @RequestHeader("X-Identificacion") String identificacion,
            @Valid @RequestBody PeticionRegistrarUsuario peticion) {
        return gestionUsuarioService.registrar(peticion, identificacion);
    }

    @Operation(summary = "Cambia el rol o el estado de un usuario")
    @PutMapping("/usuarios/{cedula}")
    public RespuestaUsuario actualizar(
            @RequestHeader("X-Identificacion") String identificacion,
            @PathVariable String cedula,
            @Valid @RequestBody PeticionActualizarUsuario peticion) {
        return gestionUsuarioService.actualizar(cedula, peticion, identificacion);
    }
}
