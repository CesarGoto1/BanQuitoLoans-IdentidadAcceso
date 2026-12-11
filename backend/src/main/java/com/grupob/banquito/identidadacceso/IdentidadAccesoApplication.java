package com.grupob.banquito.identidadacceso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

@Modulithic(systemName = "IdentidadAcceso")
@SpringBootApplication
public class IdentidadAccesoApplication {

    public static void main(String[] args) {
        SpringApplication.run(IdentidadAccesoApplication.class, args);
    }
}
