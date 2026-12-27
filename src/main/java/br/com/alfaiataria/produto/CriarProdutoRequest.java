package br.com.alfaiataria.produto;

import java.math.BigDecimal;

public record CriarProdutoRequest(String nome, BigDecimal preco) {
}