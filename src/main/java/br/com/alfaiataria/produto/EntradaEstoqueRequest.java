package br.com.alfaiataria.produto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EntradaEstoqueRequest(
        @NotNull @Positive Integer quantidade) {

}
