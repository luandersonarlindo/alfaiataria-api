package br.com.alfaiataria.cliente;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
public class MedicaoController {

    private final MedicaoRepository medicaoRepository;
    private final ClienteRepository clienteRepository;

    public MedicaoController(MedicaoRepository medicaoRepository, ClienteRepository clienteRepository) {
        this.medicaoRepository = medicaoRepository;
        this.clienteRepository = clienteRepository;
    }

    @PostMapping("/clientes/{clienteId}/medicoes")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<MedicaoResponse> criarMedicao(@PathVariable Long clienteId,
            @Valid @RequestBody CriarMedicaoRequest dados) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));

        Medicao medicao = new Medicao(
                cliente,
                LocalDate.now(), // o sistema define a data
                dados.cintura(),
                dados.entrepernas(),
                dados.comprimentoManga(),
                dados.torax(),
                dados.ombro(),
                dados.quadril(),
                dados.coxa());

        medicaoRepository.save(medicao);
        return ResponseEntity.status(HttpStatus.CREATED).body(MedicaoResponse.de(medicao));
    }

    @GetMapping("/clientes/{clienteId}/medicoes")
    public List<MedicaoResponse> listarMedicoes(@PathVariable Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }

        List<Medicao> medicoes = medicaoRepository.findByClienteIdOrderByDataDescIdDesc(clienteId);
        return medicoes.stream().map(MedicaoResponse::de).toList();
    }

    // POST /clientes/{clienteId}/medicoes: responde 201, ou 404 se o cliente não
    // existir.
    // GET /clientes/{clienteId}/medicoes: o histórico, ou 404 se o cliente não
    // existir.
}
