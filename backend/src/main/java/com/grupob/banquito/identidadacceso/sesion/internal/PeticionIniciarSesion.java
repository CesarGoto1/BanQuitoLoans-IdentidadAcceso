package com.grupob.banquito.identidadacceso.sesion.internal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PeticionIniciarSesion(
        @NotBlank(message = "es obligatorio") @Pattern(regexp = "^[0-9]{10}$", message = "debe tener 10 dígitos") String cedula) {
}
