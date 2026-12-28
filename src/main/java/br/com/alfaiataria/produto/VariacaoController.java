package br.com.alfaiataria.produto;

import org.springframework.http.HttpStatus;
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
}
