package br.com.alfaiataria.venda;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record VendaResponse(Long id, LocalDate data, BigDecimal total, List<ItemVendaResponse> itens) {

    static VendaResponse de(Venda venda) {
        return new VendaResponse(venda.getId(), venda.getData(), venda.calcularTotal(),
                venda.getItens().stream().map(ItemVendaResponse::de).toList());
    }
}