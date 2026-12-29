package br.com.alfaiataria.venda;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CriarVendaRequest(@NotNull Long clienteId, @NotEmpty List<@NotNull @Valid ItemVendaRequest> itens) {

}
