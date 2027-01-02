package br.com.alfaiataria.venda;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import br.com.alfaiataria.TestcontainersConfig;
import br.com.alfaiataria.cliente.Cliente;
import br.com.alfaiataria.cliente.ClienteRepository;
import br.com.alfaiataria.erro.EstoqueInsuficienteException;
import br.com.alfaiataria.produto.Produto;
import br.com.alfaiataria.produto.ProdutoRepository;
import br.com.alfaiataria.produto.Variacao;
import br.com.alfaiataria.produto.VariacaoRepository;

@Import(TestcontainersConfig.class)
@SpringBootTest()
class VendaSimultaneaTest {

    @Autowired
    VendaService vendaService;
    @Autowired
    ClienteRepository clienteRepository;
    @Autowired
    ProdutoRepository produtoRepository;
    @Autowired
    VariacaoRepository variacaoRepository;

    @Test
    void deveVenderAUltimaPecaUmaUnicaVez() throws Exception {
        Cliente joao = clienteRepository.save(new Cliente("João", "81999999999", null));
        Produto paleto = produtoRepository.save(new Produto("Paletó", new BigDecimal("499.90")));
        Variacao ultima = variacaoRepository.save(
                new Variacao(paleto, "TESTE-" + UUID.randomUUID(), "Azul", "M", 1));

        CriarVendaRequest pedido = new CriarVendaRequest(joao.getId(),
                List.of(new ItemVendaRequest(ultima.getId(), 1)));

        CyclicBarrier largada = new CyclicBarrier(2);
        Callable<Boolean> vender = () -> {
            largada.await(); // espera o outro vendedor
            try {
                vendaService.registrar(pedido);
                return true;
            } catch (ObjectOptimisticLockingFailureException | EstoqueInsuficienteException e) {
                return false;
            }
        };

        ExecutorService vendedores = Executors.newFixedThreadPool(2);
        Future<Boolean> ana = vendedores.submit(vender);
        Future<Boolean> beto = vendedores.submit(vender);
        int vendidas = (ana.get() ? 1 : 0) + (beto.get() ? 1 : 0);
        vendedores.shutdown();

        assertEquals(1, vendidas);
        assertEquals(0, variacaoRepository.findById(ultima.getId()).orElseThrow().getEstoque());
    }
}