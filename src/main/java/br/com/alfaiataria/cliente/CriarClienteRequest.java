package br.com.alfaiataria.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CriarClienteRequest(
        @NotBlank String nome,
        @NotBlank @Pattern(regexp = "^\\d{2}\\d{9}$", message = "Informe só os números, com DDD") String telefone,
        @Pattern(regexp = "^\\d{11}$", message = "O CPF deve ter 11 números") String cpf) {
}