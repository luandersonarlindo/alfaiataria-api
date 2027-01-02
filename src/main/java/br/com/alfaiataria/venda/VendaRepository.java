package br.com.alfaiataria.venda;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Long> {

    @EntityGraph(attributePaths = { "itens", "itens.variacao" })
    List<Venda> findByClienteIdOrderByDataDescIdDesc(Long clienteId);
}
