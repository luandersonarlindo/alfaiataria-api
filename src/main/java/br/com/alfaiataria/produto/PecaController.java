package br.com.alfaiataria.produto;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PecaController {

    private final VariacaoRepository variacaoRepository;

    public PecaController(VariacaoRepository variacaoRepository) {
        this.variacaoRepository = variacaoRepository;
    }

    @GetMapping("/pecas")
    public List<PecaResponse> consultar(@RequestParam String busca) {
        Map<Produto, List<Variacao>> porProduto = variacaoRepository
                .findByCorContainingIgnoreCaseOrSkuContainingIgnoreCaseOrProdutoNomeContainingIgnoreCase(
                        busca, busca, busca)
                .stream()
                .collect(Collectors.groupingBy(Variacao::getProduto, LinkedHashMap::new, Collectors.toList()));

        return porProduto.entrySet().stream()
                .map(entrada -> PecaResponse.de(entrada.getKey(), entrada.getValue()))
                .toList();
    }
}
