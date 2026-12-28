package br.com.alfaiataria.cliente;

public record ClienteResponse(
        Long id,
        String nome,
        String telefone,
        String cpf) {
}