package br.com.alfaiataria.produto;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
public class VariacaoController {

    private final ProdutoRepository produtoRepository;
    private final VariacaoRepository variacaoRepository;

    public VariacaoController(ProdutoRepository produtoRepository, VariacaoRepository variacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.variacaoRepository = variacaoRepository;
    }

    @PostMapping("/produtos/{produtoId}/variacoes")
    @ResponseStatus(HttpStatus.CREATED)
    public VariacaoResponse criar(@PathVariable Long produtoId,
            @Valid @RequestBody CriarVariacaoRequest dados) {
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto não encontrado"));

        Variacao variacao = new Variacao(produto, dados.sku(), dados.cor(),
                dados.tamanho(), dados.estoque());

        return VariacaoResponse.de(variacaoRepository.save(variacao));
    }

    @PostMapping("/variacoes/{id}/entradas")
    public VariacaoResponse darEntrada(@PathVariable Long id,
            @Valid @RequestBody EntradaEstoqueRequest dados) {
        Variacao variacao = variacaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variação não encontrada"));
        variacao.darEntrada(dados.quantidade());
        return VariacaoResponse.de(variacaoRepository.save(variacao));
    }

    @GetMapping("/produtos/{produtoId}/variacoes")
    public List<VariacaoResponse> listar(@PathVariable Long produtoId) {
        if (!produtoRepository.existsById(produtoId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Produto não encontrado");
        }
        return variacaoRepository.findByProdutoId(produtoId)
                .stream()
                .map(VariacaoResponse::de)
                .toList();
    }
}
