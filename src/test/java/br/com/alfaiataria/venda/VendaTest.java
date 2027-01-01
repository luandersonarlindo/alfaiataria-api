package br.com.alfaiataria.venda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.alfaiataria.cliente.Cliente;
import br.com.alfaiataria.produto.Produto;
import br.com.alfaiataria.produto.Variacao;

@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class VendaTest {

    private final Cliente joao = new Cliente("João", "81999999999", null);

    @Test
    void deveSomarOTotalEBaixarOEstoque() {
        Produto paleto = new Produto("Paletó", new BigDecimal("499.90"));
        Variacao variacaoPaleto = new Variacao(paleto, "PAL-001", "Preto", "M", 10);
        Produto calca = new Produto("Calça", new BigDecimal("199.90"));
        Variacao variacaoCalca = new Variacao(calca, "CAL-001", "Azul", "M", 10);
        Venda venda = new Venda(joao, LocalDate.now());

        venda.adicionarItem(variacaoPaleto, 1);
        venda.adicionarItem(variacaoCalca, 2);

        assertEquals(new BigDecimal("899.70"), venda.calcularTotal());
        assertEquals(9, variacaoPaleto.getEstoque());
        assertEquals(8, variacaoCalca.getEstoque());
    }

    @Test
    void naoDeveVenderQuantidadeNegativa() {
        Produto calca = new Produto("Calça", new BigDecimal("199.90"));
        Variacao variacaoCalca = new Variacao(calca, "CAL-001", "Azul", "M", 10);

        Venda venda = new Venda(joao, LocalDate.now());
        venda.adicionarItem(variacaoCalca, 1);
        // preparar: uma calça com 10 no estoque e uma venda

        assertThrows(IllegalArgumentException.class, () -> venda.adicionarItem(variacaoCalca, -2));

        assertEquals(9, variacaoCalca.getEstoque());

        assertEquals(new BigDecimal("199.90"), venda.calcularTotal());

        // conferir: o estoque e o total continuam como antes?
    }
}
