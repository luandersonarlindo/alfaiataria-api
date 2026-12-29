package br.com.alfaiataria.cliente;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicaoRepository extends JpaRepository<Medicao, Long> {

    List<Medicao> findByClienteIdOrderByDataDescIdDesc(Long clienteId);
}
