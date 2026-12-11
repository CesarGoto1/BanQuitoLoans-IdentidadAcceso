package com.grupob.banquito.identidadacceso.sesion.internal;

import com.grupob.banquito.identidadacceso.usuario.CedulaInvalidaException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioInactivoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import java.util.stream.Collectors;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice(basePackages = "com.grupob.banquito.identidadacceso.sesion")
public class ManejadorExcepcionSesion {

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ProblemDetail manejarNoEncontrado(UsuarioNoEncontradoException excepcion) {
        return problema(HttpStatus.UNAUTHORIZED, "Cédula no registrada", "La cédula ingresada no tiene acceso a BanQuito.");
    }

    @ExceptionHandler(UsuarioInactivoException.class)
    public ProblemDetail manejarInactivo(UsuarioInactivoException excepcion) {
        return problema(HttpStatus.FORBIDDEN, "Usuario inactivo", "Su usuario está inactivo. Comuníquese con el banco.");
    }

    @ExceptionHandler(CedulaInvalidaException.class)
    public ProblemDetail manejarCedulaInvalida(CedulaInvalidaException excepcion) {
        return problema(HttpStatus.BAD_REQUEST, "Datos no válidos", excepcion.getMessage());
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

    private ProblemDetail problema(HttpStatus estado, String titulo, String detalle) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(estado, detalle);
        problema.setTitle(titulo);
        return problema;
    }
}
