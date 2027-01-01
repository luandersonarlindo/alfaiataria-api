package br.com.alfaiataria.produto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.alfaiataria.erro.EstoqueInsuficienteException;

@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class VariacaoTest {

    private Variacao criarComEstoque(int estoque) {
        Produto produto = new Produto("Paletó Slim", new BigDecimal("499.90"));
        return new Variacao(produto, "PAL-SLIM-PRE-50", "Preto", "50", estoque);
    }

    @Test
    void deveVenderAUltimaPeca() {
        Variacao variacao = criarComEstoque(3); // preparar

        variacao.darBaixa(3); // agir

        assertEquals(0, variacao.getEstoque()); // conferir
    }

    @Test
    void naoDeveVenderMaisDoQueTem() {
        Variacao variacao = criarComEstoque(3);

        assertThrows(EstoqueInsuficienteException.class, () -> variacao.darBaixa(4));

        assertEquals(3, variacao.getEstoque());
    }

    @Test
    void deveAumentarOEstoqueNaEntrada() {
        Variacao variacao = criarComEstoque(3);
        variacao.darEntrada(2);
        assertEquals(5, variacao.getEstoque());
    }

    @Test
    void naoDeveAceitarEntradaNegativa() {
        Variacao variacao = criarComEstoque(3);

        assertThrows(IllegalArgumentException.class, () -> variacao.darEntrada(-2));

        assertEquals(3, variacao.getEstoque());
    }
}