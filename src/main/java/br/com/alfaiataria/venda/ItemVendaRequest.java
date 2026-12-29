package br.com.alfaiataria.venda;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ItemVendaRequest(@NotNull Long variacaoId, @NotNull @Positive Integer quantidade) {
    
}
