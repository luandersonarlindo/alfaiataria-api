package br.com.alfaiataria.venda;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.alfaiataria.cliente.Cliente;
import br.com.alfaiataria.cliente.ClienteRepository;
import br.com.alfaiataria.erro.RegraDeNegocioException;
import br.com.alfaiataria.produto.Variacao;
import br.com.alfaiataria.produto.VariacaoRepository;

@Service
class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final VariacaoRepository variacaoRepository;

    // construtor com os três, como no MedicaoController

    public VendaService(VendaRepository vendaRepository, ClienteRepository clienteRepository,
            VariacaoRepository variacaoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.variacaoRepository = variacaoRepository;
    }

    @Transactional
    public Venda registrar(CriarVendaRequest dados) {
        Cliente cliente = null;

        if (dados.clienteId() != null) {
            cliente = clienteRepository.findById(dados.clienteId())
                    .orElseThrow(() -> new RegraDeNegocioException("Cliente não encontrado"));
        }

        Venda venda = new Venda(cliente, LocalDate.now());

        for (ItemVendaRequest item : dados.itens()) {
            Variacao variacao = variacaoRepository.findById(item.variacaoId())
                    .orElseThrow(() -> new RegraDeNegocioException("Variação não encontrada"));
            venda.adicionarItem(variacao, item.quantidade());
        }

        return vendaRepository.save(venda);
    }
}
