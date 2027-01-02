package br.com.alfaiataria.venda;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.alfaiataria.cliente.ClienteRepository;
import jakarta.validation.Valid;

@RestController
public class VendaController {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    private final VendaService vendaService;

    public VendaController(VendaService vendaService, VendaRepository vendaRepository,
            ClienteRepository clienteRepository) {
        this.vendaService = vendaService;
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
    }

    @PostMapping("/vendas")
    @ResponseStatus(code = HttpStatus.CREATED)
    public VendaResponse registrar(@RequestBody @Valid CriarVendaRequest dados) {
        return VendaResponse.de(vendaService.registrar(dados));
    }

    @GetMapping("/clientes/{clienteId}/vendas")
    public List<VendaResponse> listarDoCliente(@PathVariable Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }

        return vendaRepository.findByClienteIdOrderByDataDescIdDesc(clienteId).stream().map(VendaResponse::de).toList();
    }

}