package br.com.alfaiataria.produto;

public record TamanhoResponse(Long variacaoId, String sku, String cor, String tamanho, Integer estoque) {

    static TamanhoResponse de(Variacao variacao) {
        return new TamanhoResponse(
                variacao.getId(),
                variacao.getSku(),
                variacao.getCor(),
                variacao.getTamanho(),
                variacao.getEstoque()
        );
    }

}
