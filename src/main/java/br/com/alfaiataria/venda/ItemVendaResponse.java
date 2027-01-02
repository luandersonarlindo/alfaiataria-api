package br.com.alfaiataria.venda;

import java.math.BigDecimal;

public record ItemVendaResponse(Long id, Long variacaoId, String sku,
        Integer quantidade, BigDecimal precoUnitario) {

    static ItemVendaResponse de(ItemVenda item) {
        return new ItemVendaResponse(
                item.getId(),
                item.getVariacao().getId(),
                item.getVariacao().getSku(),
                item.getQuantidade(),
                item.getPrecoUnitario());
    }
}