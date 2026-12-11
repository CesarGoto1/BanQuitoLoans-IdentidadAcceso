package com.grupob.banquito.identidadacceso;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularidadTest {

    @Test
    void verificaLaEstructuraDeModulos() {
        ApplicationModules.of(IdentidadAccesoApplication.class).verify();
    }
}
