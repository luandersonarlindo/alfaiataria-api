package br.com.alfaiataria.produto;

import java.math.BigDecimal;
import java.util.List;

public record PecaResponse(Long produtoId, String nome, BigDecimal preco, List<TamanhoResponse> variacoes) {

    static PecaResponse de(Produto produto, List<Variacao> variacoes) {
        return new PecaResponse(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                variacoes.stream().map(TamanhoResponse::de).toList());
    }
}
