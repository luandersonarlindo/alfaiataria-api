package br.com.alfaiataria.produto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record EntradaEstoqueRequest(
        @NotNull @PositiveOrZero Integer quantidade) {

}
