package com.grupob.banquito.identidadacceso.usuario.internal;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Integer> {

    Optional<Rol> findByCodigo(String codigo);

    List<Rol> findAllByOrderByCodigo();
}
