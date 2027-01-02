package br.com.alfaiataria.clientes;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import br.com.alfaiataria.TestcontainersConfig;

@Import(TestcontainersConfig.class)
@SpringBootTest
@AutoConfigureMockMvc
class BuscaClienteTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRecusarBuscaComMenosDeTresCaracteres() throws Exception {
        mockMvc.perform(get("/clientes").param("busca", "Jo"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Informe pelo menos 3 caracteres"));
    }
}