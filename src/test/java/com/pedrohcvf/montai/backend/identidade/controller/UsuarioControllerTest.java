package com.pedrohcvf.montai.backend.identidade.controller;

import com.pedrohcvf.montai.backend.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String JSON = """
              {"nome":"Pedro","email":"%s","senha":"12345678","cpf":"%s","aceitouTermos":true}
              """;

    @Test
    void deveCadastrarERetornar201() throws Exception {
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("pedro@teste.com", "111.444.777-35")))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    void deveRetornar409QuandoEmailJaExiste() throws Exception {
        String corpo = JSON.formatted("repetido@teste.com", "111.444.777-35");

        mockMvc.perform(post("/usuarios").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/usuarios").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("Email já cadastrado."));
    }

    @Test
    void deveRetornar409QuandoCpfJaExiste() throws Exception {
        mockMvc.perform(post("/usuarios").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("primeiro@teste.com", "111.444.777-35")))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/usuarios").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("segundo@teste.com", "11144477735")))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("CPF já cadastrado."));
    }

    @Test
    void deveRetornar400QuandoCpfInvalido() throws Exception {
        mockMvc.perform(post("/usuarios").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("invalido@teste.com", "111.222.333-44")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erros.cpf").value("CPF inválido"));
    }
}
