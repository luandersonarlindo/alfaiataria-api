package br.com.alfaiataria.venda;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VendaResponse(Long id, LocalDate data, BigDecimal total) {

    static VendaResponse de(Venda venda) {
        return new VendaResponse(venda.getId(), venda.getData(), venda.calcularTotal());
    }
}