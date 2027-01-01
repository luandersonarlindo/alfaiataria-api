package br.com.alfaiataria.cliente;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @PostMapping("/clientes")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ClienteResponse> criarCliente(@RequestBody @Valid CriarClienteRequest request) {
        Cliente cliente = new Cliente(request.nome(), request.telefone(), request.cpf());
        clienteRepository.save(cliente);
        ClienteResponse response = new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getTelefone(),
                cliente.getCpf());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<ClienteResponse> listar(@PathVariable Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        ClienteResponse response = new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getTelefone(),
                cliente.getCpf());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/clientes")
    public List<ClienteResponse> pesquisar(@RequestParam String busca) {
        if (busca.trim().length() < 3) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe pelo menos 3 caracteres");
        }

        return clienteRepository.findByNomeContainingIgnoreCaseOrTelefoneContaining(busca, busca)
                .stream()
                .map(cliente -> new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getTelefone(),
                        cliente.getCpf()))
                .toList();
    }

}
