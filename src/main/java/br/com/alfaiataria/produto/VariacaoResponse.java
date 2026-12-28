package br.com.alfaiataria.produto;

public record VariacaoResponse(Long id, String sku, String cor,
        String tamanho, Integer estoque) {

    public static VariacaoResponse de(Variacao v) {
        return new VariacaoResponse(v.getId(), v.getSku(), v.getCor(), v.getTamanho(), v.getEstoque());
    }
}