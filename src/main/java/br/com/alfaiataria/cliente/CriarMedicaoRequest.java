package br.com.alfaiataria.cliente;

import java.math.BigDecimal;

import jakarta.validation.constraints.Positive;

public record CriarMedicaoRequest(
                @Positive BigDecimal cintura,
                @Positive BigDecimal entrepernas,
                @Positive BigDecimal comprimentoManga,
                @Positive BigDecimal torax,
                @Positive BigDecimal ombro,
                @Positive BigDecimal quadril,
                @Positive BigDecimal coxa) {
}