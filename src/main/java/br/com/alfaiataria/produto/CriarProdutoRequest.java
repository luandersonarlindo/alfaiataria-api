package br.com.alfaiataria.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CriarProdutoRequest(
        @NotBlank String nome,
        @NotNull @PositiveOrZero BigDecimal preco) {
}