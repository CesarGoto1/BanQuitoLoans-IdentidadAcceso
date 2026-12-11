package com.grupob.banquito.identidadacceso.sesion.internal;

import com.grupob.banquito.identidadacceso.usuario.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Sesiones", description = "Inicio de sesión simulado por cédula")
@RestController
@RequestMapping("/api/sesiones")
public class SesionController {

    private final UsuarioService usuarioService;

    public SesionController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Inicia sesión con la cédula y devuelve el rol del usuario")
    @PostMapping
    public RespuestaSesion iniciar(@Valid @RequestBody PeticionIniciarSesion peticion) {
        return RespuestaSesion.desde(usuarioService.autenticar(peticion.cedula().trim()));
    }
}
