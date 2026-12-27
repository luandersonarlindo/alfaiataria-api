package br.com.alfaiataria;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/status")        // o caminho do endpoint
    public String status() {
        return "API está funcionando!";         // a mensagem que vai aparecer
    }
}