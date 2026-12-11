package com.grupob.banquito.identidadacceso.publicacion.internal;

import com.grupob.banquito.identidadacceso.grpc.IdentidadAccesoGrpcGrpc;
import com.grupob.banquito.identidadacceso.grpc.PeticionValidarUsuario;
import com.grupob.banquito.identidadacceso.grpc.RespuestaValidarUsuario;
import com.grupob.banquito.identidadacceso.usuario.CedulaInvalidaException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioService;
import com.grupob.banquito.identidadacceso.usuario.UsuarioValidado;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class IdentidadAccesoGrpcController extends IdentidadAccesoGrpcGrpc.IdentidadAccesoGrpcImplBase {

    private final UsuarioService usuarioService;

    public IdentidadAccesoGrpcController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public void validarUsuario(PeticionValidarUsuario peticion, StreamObserver<RespuestaValidarUsuario> observador) {
        try {
            UsuarioValidado usuario = usuarioService.validar(peticion.getCedula());
            observador.onNext(RespuestaValidarUsuario.newBuilder()
                    .setCedula(usuario.cedula())
                    .setNombre(usuario.nombre())
                    .setRol(usuario.rol())
                    .setNombreRol(usuario.nombreRol())
                    .setActivo(usuario.activo())
                    .build());
            observador.onCompleted();
        } catch (UsuarioNoEncontradoException excepcion) {
            observador.onError(Status.NOT_FOUND.withDescription(excepcion.getMessage()).asRuntimeException());
        } catch (CedulaInvalidaException excepcion) {
            observador.onError(Status.INVALID_ARGUMENT.withDescription(excepcion.getMessage()).asRuntimeException());
        }
    }
}
