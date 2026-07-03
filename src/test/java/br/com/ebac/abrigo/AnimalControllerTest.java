package br.com.ebac.abrigo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AnimalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCadastrarGato() throws Exception {
        String payload = """
                {
                  "nome": "Nina",
                  "raca": "Persa",
                  "idade": 4,
                  "dataResgate": "%s",
                  "funcionarioId": 1,
                  "fivFelvNegativo": true
                }
                """.formatted(LocalDate.now());

        mockMvc.perform(post("/animais/gatos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipo").value("GATO"))
                .andExpect(jsonPath("$.nome").value("Nina"))
                .andExpect(jsonPath("$.fivFelvNegativo").value(true));
    }

    @Test
    void deveListarResgatesPorFuncionario() throws Exception {
        mockMvc.perform(get("/animais/resgates-por-funcionario")
                        .param("dataInicio", LocalDate.now().minusMonths(1).toString())
                        .param("dataFim", LocalDate.now().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(1)))
                .andExpect(jsonPath("$[0].funcionarioId").exists())
                .andExpect(jsonPath("$[0].quantidadeAnimais").exists());
    }

    @Test
    void deveRecusarIntervaloMaiorQueUmAno() throws Exception {
        mockMvc.perform(get("/animais/resgates-por-funcionario")
                        .param("dataInicio", LocalDate.now().minusYears(2).toString())
                        .param("dataFim", LocalDate.now().toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("O intervalo maximo permitido para consulta e de um ano."));
    }
}
