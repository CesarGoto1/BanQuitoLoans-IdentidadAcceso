package com.grupob.banquito.identidadacceso.usuario.internal;

import com.grupob.banquito.identidadacceso.usuario.CedulaInvalidaException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import java.util.stream.Collectors;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice(basePackages = "com.grupob.banquito.identidadacceso.usuario")
public class ManejadorExcepcionUsuario {

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ProblemDetail manejarNoEncontrado(UsuarioNoEncontradoException excepcion) {
        return problema(HttpStatus.NOT_FOUND, "Usuario no encontrado", excepcion.getMessage());
    }

    @ExceptionHandler(RolNoEncontradoException.class)
    public ProblemDetail manejarRolNoEncontrado(RolNoEncontradoException excepcion) {
        return problema(HttpStatus.CONFLICT, "Rol no disponible", excepcion.getMessage());
    }

    @ExceptionHandler(CedulaInvalidaException.class)
    public ProblemDetail manejarCedulaInvalida(CedulaInvalidaException excepcion) {
        return problema(HttpStatus.BAD_REQUEST, "Datos no válidos", excepcion.getMessage());
    }

    @ExceptionHandler(UsuarioDuplicadoException.class)
    public ProblemDetail manejarDuplicado(UsuarioDuplicadoException excepcion) {
        return problema(HttpStatus.CONFLICT, "No se puede registrar el usuario", excepcion.getMessage());
    }

    @ExceptionHandler(UsuarioNoModificableException.class)
    public ProblemDetail manejarNoModificable(UsuarioNoModificableException excepcion) {
        return problema(HttpStatus.CONFLICT, "No se puede modificar el usuario", excepcion.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail manejarDatosInvalidos(MethodArgumentNotValidException excepcion) {
        String detalle = excepcion.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return problema(HttpStatus.BAD_REQUEST, "Datos no válidos", detalle);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail manejarCuerpoIlegible(HttpMessageNotReadableException excepcion) {
        return problema(HttpStatus.BAD_REQUEST, "Datos no válidos", "El cuerpo de la petición no tiene el formato esperado.");
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ProblemDetail manejarCabeceraFaltante(MissingRequestHeaderException excepcion) {
        return problema(HttpStatus.BAD_REQUEST, "Datos no válidos", "Falta la cabecera " + excepcion.getHeaderName() + ".");
    }

    private ProblemDetail problema(HttpStatus estado, String titulo, String detalle) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(estado, detalle);
        problema.setTitle(titulo);
        return problema;
    }
}
