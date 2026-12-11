package com.grupob.banquito.identidadacceso.sesion.internal;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.grupob.banquito.identidadacceso.usuario.UsuarioInactivoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioNoEncontradoException;
import com.grupob.banquito.identidadacceso.usuario.UsuarioService;
import com.grupob.banquito.identidadacceso.usuario.UsuarioValidado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class SesionControllerTest {

    private UsuarioService usuarioService;
    private MockMvc mockMvc;

    @BeforeEach
    void preparar() {
        usuarioService = mock(UsuarioService.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new SesionController(usuarioService))
                .setControllerAdvice(new ManejadorExcepcionSesion())
                .build();
    }

    @Test
    void devuelveElRolAlIniciarSesion() throws Exception {
        when(usuarioService.autenticar("1712345678"))
                .thenReturn(new UsuarioValidado("1712345678", "Ana Isabel Pérez López", "CLIENTE", "Cliente", true));

        mockMvc.perform(post("/api/sesiones").contentType(MediaType.APPLICATION_JSON).content("{\"cedula\":\"1712345678\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rol").value("CLIENTE"))
                .andExpect(jsonPath("$.nombre").value("Ana Isabel Pérez López"));
    }

    @Test
    void respondeNoAutorizadoSiLaCedulaNoExiste() throws Exception {
        when(usuarioService.autenticar("1712345678")).thenThrow(new UsuarioNoEncontradoException("1712345678"));

        mockMvc.perform(post("/api/sesiones").contentType(MediaType.APPLICATION_JSON).content("{\"cedula\":\"1712345678\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void respondeProhibidoSiElUsuarioEstaInactivo() throws Exception {
        when(usuarioService.autenticar("1712345678")).thenThrow(new UsuarioInactivoException("1712345678"));

        mockMvc.perform(post("/api/sesiones").contentType(MediaType.APPLICATION_JSON).content("{\"cedula\":\"1712345678\"}"))
                .andExpect(status().isForbidden());
    }

    @Test
    void validaElFormatoDeLaCedula() throws Exception {
        mockMvc.perform(post("/api/sesiones").contentType(MediaType.APPLICATION_JSON).content("{\"cedula\":\"abc\"}"))
                .andExpect(status().isBadRequest());
    }
}
