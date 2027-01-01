package br.com.alfaiataria.clientes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.alfaiataria.cliente.Cliente;
import br.com.alfaiataria.cliente.Medicao;
import br.com.alfaiataria.erro.RegraDeNegocioException;

@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class MedicaoTest {

    private final Cliente joao = new Cliente("João", "81999999999", null);

    @Test
    void deveAceitarSoACintura() {
        Medicao medicao = new Medicao(joao, LocalDate.now(),
                new BigDecimal(81.5), null, null, null, null, null, null);

        assertEquals(new BigDecimal(81.5), medicao.getCintura());
        assertNull(medicao.getComprimentoManga());
    }

    @Test
    void deveRecusarMedicaoSemNenhumaMedida() {
        assertThrows(RegraDeNegocioException.class,
                () -> new Medicao(joao, LocalDate.now(), null, null, null, null, null, null, null)); // a ação que deve
                                                                                                     // dar erro
    }
}