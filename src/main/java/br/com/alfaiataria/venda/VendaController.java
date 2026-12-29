package br.com.alfaiataria.venda;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping("/vendas")
    @ResponseStatus(code = HttpStatus.CREATED)
    public VendaResponse registrar(@RequestBody @Valid CriarVendaRequest dados) {
        return VendaResponse.de(vendaService.registrar(dados));
    }

}