package br.com.alfaiataria.venda;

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
@SpringBootTest()
@AutoConfigureMockMvc
class ComprasClienteTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveResponder404QuandoClienteNaoExiste() throws Exception {
        mockMvc.perform(get("/clientes/{clienteId}/vendas", -1L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Cliente não encontrado"));
    }
}
