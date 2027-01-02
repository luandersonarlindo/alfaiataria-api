package br.com.alfaiataria.venda;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import br.com.alfaiataria.TestcontainersConfig;
import br.com.alfaiataria.produto.Produto;
import br.com.alfaiataria.produto.ProdutoRepository;
import br.com.alfaiataria.produto.Variacao;
import br.com.alfaiataria.produto.VariacaoRepository;

@Import(TestcontainersConfig.class)
@SpringBootTest()
class VendaSemClienteTest {

    @Autowired
    VendaService vendaService;
    @Autowired
    ProdutoRepository produtoRepository;
    @Autowired
    VariacaoRepository variacaoRepository;

    @Test
    void deveRegistrarVendaSemCliente() {
        // preparar: salve um Produto e uma Variacao com estoque 1
        Produto paleto = produtoRepository.save(new Produto("Paletó", new BigDecimal("499.90")));
        Variacao ultima = variacaoRepository.save(
                new Variacao(paleto, "TESTE-" + UUID.randomUUID(), "Azul", "M", 1));

        CriarVendaRequest pedido = new CriarVendaRequest(null,
                List.of(new ItemVendaRequest(ultima.getId(), 1)));

        Venda venda = vendaService.registrar(pedido);

        assertNotNull(venda.getId());
        assertNull(venda.getCliente());
    }
}
