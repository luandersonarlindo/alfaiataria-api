package br.com.alfaiataria.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CriarVariacaoRequest(
                @NotBlank String sku,
                @NotBlank String cor,
                @NotBlank String tamanho,
                @NotNull @PositiveOrZero Integer estoque) {
}