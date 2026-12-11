package com.grupob.banquito.identidadacceso.usuario.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.grupob.banquito.identidadacceso.usuario.CedulaInvalidaException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioInactivoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioValidado;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioServiceImplTest {

    private static final String ANALISTA = "1700000001";
    private static final String CLIENTE = "1712345678";

    private UsuarioRepository usuarioRepository;
    private RolRepository rolRepository;
    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    void preparar() {
        usuarioRepository = mock(UsuarioRepository.class);
        rolRepository = mock(RolRepository.class);
        usuarioService = new UsuarioServiceImpl(usuarioRepository, rolRepository);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocacion -> invocacion.getArgument(0));
        when(rolRepository.findByCodigo("CLIENTE")).thenReturn(Optional.of(rol("CLIENTE", true)));
        when(rolRepository.findByCodigo("ANALISTA")).thenReturn(Optional.of(rol("ANALISTA", true)));
    }

    @Test
    void autenticaUnUsuarioActivoYDevuelveSuRol() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.of(usuario(CLIENTE, rol("CLIENTE", true), true)));

        UsuarioValidado usuario = usuarioService.autenticar(CLIENTE);

        assertThat(usuario.rol()).isEqualTo("CLIENTE");
        assertThat(usuario.nombre()).isEqualTo("Ana Isabel Pérez López");
        assertThat(usuario.activo()).isTrue();
    }

    @Test
    void rechazaElInicioDeSesionDeUnaCedulaNoRegistrada() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.autenticar(CLIENTE))
                .isInstanceOf(UsuarioNoEncontradoException.class);
    }

    @Test
    void rechazaElInicioDeSesionDeUnUsuarioInactivo() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.of(usuario(CLIENTE, rol("CLIENTE", true), false)));

        assertThatThrownBy(() -> usuarioService.autenticar(CLIENTE))
                .isInstanceOf(UsuarioInactivoException.class);
    }

    @Test
    void rechazaElInicioDeSesionCuandoElRolEstaInactivo() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.of(usuario(CLIENTE, rol("CLIENTE", false), true)));

        assertThatThrownBy(() -> usuarioService.autenticar(CLIENTE))
                .isInstanceOf(UsuarioInactivoException.class);
    }

    @Test
    void validarInformaElEstadoSinLanzarErrorPorInactivo() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.of(usuario(CLIENTE, rol("CLIENTE", true), false)));

        assertThat(usuarioService.validar(CLIENTE).activo()).isFalse();
    }

    @Test
    void rechazaCedulasQueNoTienenDiezDigitos() {
        assertThatThrownBy(() -> usuarioService.validar("17123"))
                .isInstanceOf(CedulaInvalidaException.class);
    }

    @Test
    void registraUnUsuarioConElRolYLaAuditoria() {
        when(usuarioRepository.existsByCedula(CLIENTE)).thenReturn(false);

        RespuestaUsuario respuesta = usuarioService.registrar(new PeticionRegistrarUsuario(CLIENTE, "Ana Isabel Pérez López", "cliente"), ANALISTA);

        assertThat(respuesta.rol()).isEqualTo("CLIENTE");
        assertThat(respuesta.activo()).isTrue();
        assertThat(respuesta.fechaCreacion()).isNotNull();
    }

    @Test
    void rechazaRegistrarUnaCedulaRepetida() {
        when(usuarioRepository.existsByCedula(CLIENTE)).thenReturn(true);

        assertThatThrownBy(() -> usuarioService.registrar(new PeticionRegistrarUsuario(CLIENTE, "Ana Isabel Pérez López", "CLIENTE"), ANALISTA))
                .isInstanceOf(UsuarioDuplicadoException.class);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void cambiaElRolYElEstadoDejandoAuditoria() {
        when(usuarioRepository.findByCedula(CLIENTE)).thenReturn(Optional.of(usuario(CLIENTE, rol("CLIENTE", true), true)));

        RespuestaUsuario respuesta = usuarioService.actualizar(CLIENTE, new PeticionActualizarUsuario("Ana Isabel Pérez López", "ANALISTA", false), ANALISTA);

        assertThat(respuesta.rol()).isEqualTo("ANALISTA");
        assertThat(respuesta.activo()).isFalse();
        assertThat(respuesta.fechaModificacion()).isNotNull();
    }

    @Test
    void noPermiteQueElAnalistaModifiqueSuPropioUsuario() {
        when(usuarioRepository.findByCedula(ANALISTA)).thenReturn(Optional.of(usuario(ANALISTA, rol("ANALISTA", true), true)));

        assertThatThrownBy(() -> usuarioService.actualizar(ANALISTA, new PeticionActualizarUsuario("Ana Isabel Pérez López", "CLIENTE", true), ANALISTA))
                .isInstanceOf(UsuarioNoModificableException.class);
    }

    @Test
    void fallaSiElRolNoExisteEnLaBase() {
        when(usuarioRepository.existsByCedula(CLIENTE)).thenReturn(false);
        when(rolRepository.findByCodigo("CLIENTE")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.registrar(new PeticionRegistrarUsuario(CLIENTE, "Ana Isabel Pérez López", "CLIENTE"), ANALISTA))
                .isInstanceOf(RolNoEncontradoException.class);
    }

    private Rol rol(String codigo, boolean activo) {
        Rol rol = new Rol(codigo.equals("CLIENTE") ? 1 : 2);
        rol.setCodigo(codigo);
        rol.setNombre(codigo.equals("CLIENTE") ? "Cliente" : "Analista de crédito");
        rol.setActivo(activo);
        return rol;
    }

    private Usuario usuario(String cedula, Rol rol, boolean activo) {
        Usuario usuario = new Usuario(1);
        usuario.setCedula(cedula);
        usuario.setNombre("Ana Isabel Pérez López");
        usuario.setRol(rol);
        usuario.setActivo(activo);
        return usuario;
    }
}
