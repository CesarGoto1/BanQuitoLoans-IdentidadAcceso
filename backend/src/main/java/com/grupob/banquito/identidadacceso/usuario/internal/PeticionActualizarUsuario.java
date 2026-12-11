package com.grupob.banquito.identidadacceso.usuario.internal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PeticionActualizarUsuario(
        @NotBlank(message = "es obligatorio") @Size(max = 100, message = "admite máximo 100 caracteres") String nombre,
        @NotBlank(message = "es obligatorio") @Pattern(regexp = "^(?i)(CLIENTE|ANALISTA)$", message = "debe ser CLIENTE o ANALISTA") String rol,
        @NotNull(message = "es obligatorio") Boolean activo) {
}
