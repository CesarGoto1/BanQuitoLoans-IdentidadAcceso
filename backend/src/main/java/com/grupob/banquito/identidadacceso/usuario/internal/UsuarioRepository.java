package com.grupob.banquito.identidadacceso.usuario.internal;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    @EntityGraph(attributePaths = "rol")
    Optional<Usuario> findByCedula(String cedula);

    boolean existsByCedula(String cedula);

    @EntityGraph(attributePaths = "rol")
    Page<Usuario> findAllByOrderByCedula(Pageable paginacion);

    @EntityGraph(attributePaths = "rol")
    Page<Usuario> findByRolCodigoOrderByCedula(String codigoRol, Pageable paginacion);
}
