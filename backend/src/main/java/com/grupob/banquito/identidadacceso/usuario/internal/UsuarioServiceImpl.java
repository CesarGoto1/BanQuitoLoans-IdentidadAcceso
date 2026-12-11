package com.grupob.banquito.identidadacceso.usuario.internal;

import com.grupob.banquito.identidadacceso.usuario.CedulaInvalidaException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioInactivoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioService;
import com.grupob.banquito.identidadacceso.usuario.UsuarioValidado;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService, GestionUsuarioService {

    private static final String FORMATO_CEDULA = "^[0-9]{10}$";

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioValidado validar(String cedula) {
        Usuario usuario = buscar(cedula);
        return new UsuarioValidado(
                usuario.getCedula(),
                usuario.getNombre(),
                usuario.getRol().getCodigo(),
                usuario.getRol().getNombre(),
                usuario.puedeIniciarSesion());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioValidado autenticar(String cedula) {
        UsuarioValidado usuario = validar(cedula);
        if (!usuario.activo()) {
            throw new UsuarioInactivoException(usuario.cedula());
        }
        return usuario;
    }

    @Override
    @Transactional
    public RespuestaUsuario registrar(PeticionRegistrarUsuario peticion, String usuario) {
        String cedula = peticion.cedula().trim();
        if (usuarioRepository.existsByCedula(cedula)) {
            throw new UsuarioDuplicadoException(cedula);
        }
        Usuario nuevo = new Usuario();
        nuevo.setCedula(cedula);
        nuevo.setNombre(peticion.nombre().trim());
        nuevo.setRol(buscarRol(peticion.rol()));
        nuevo.setActivo(Boolean.TRUE);
        nuevo.setUsuarioCreacion(usuario);
        nuevo.setFechaCreacion(OffsetDateTime.now());
        return RespuestaUsuario.desde(usuarioRepository.save(nuevo));
    }

    @Override
    @Transactional
    public RespuestaUsuario actualizar(String cedula, PeticionActualizarUsuario peticion, String usuario) {
        Usuario existente = buscar(cedula);
        if (existente.getCedula().equals(usuario)) {
            throw new UsuarioNoModificableException("No puede cambiar el rol ni el estado de su propio usuario.");
        }
        existente.setNombre(peticion.nombre().trim());
        existente.setRol(buscarRol(peticion.rol()));
        existente.setActivo(peticion.activo());
        existente.setUsuarioModificacion(usuario);
        existente.setFechaModificacion(OffsetDateTime.now());
        return RespuestaUsuario.desde(usuarioRepository.save(existente));
    }

    @Override
    @Transactional(readOnly = true)
    public RespuestaUsuario obtener(String cedula) {
        return RespuestaUsuario.desde(buscar(cedula));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RespuestaUsuario> listar(String rol, Pageable paginacion) {
        if (rol == null || rol.isBlank()) {
            return usuarioRepository.findAllByOrderByCedula(paginacion).map(RespuestaUsuario::desde);
        }
        return usuarioRepository.findByRolCodigoOrderByCedula(rol.trim().toUpperCase(), paginacion)
                .map(RespuestaUsuario::desde);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RespuestaRol> listarRoles() {
        return rolRepository.findAllByOrderByCodigo().stream()
                .map(RespuestaRol::desde)
                .toList();
    }

    private Usuario buscar(String cedula) {
        if (cedula == null || !cedula.trim().matches(FORMATO_CEDULA)) {
            throw new CedulaInvalidaException();
        }
        return usuarioRepository.findByCedula(cedula.trim())
                .orElseThrow(() -> new UsuarioNoEncontradoException(cedula.trim()));
    }

    private Rol buscarRol(String codigo) {
        String codigoRol = codigo.trim().toUpperCase();
        return rolRepository.findByCodigo(codigoRol)
                .orElseThrow(() -> new RolNoEncontradoException(codigoRol));
    }
}
