package br.com.alfaiataria.produto;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariacaoRepository extends JpaRepository<Variacao, Long> {

    List<Variacao> findByProdutoId(Long produtoId);

    @EntityGraph(attributePaths = { "produto" })
    List<Variacao> findByCorContainingIgnoreCaseOrSkuContainingIgnoreCaseOrProdutoNomeContainingIgnoreCase(
            String cor, String sku, String nome);
}