package br.com.alfaiataria.cliente;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MedicaoResponse(
        Long id,
        LocalDate data,
        BigDecimal cintura,
        BigDecimal entrepernas,
        BigDecimal comprimentoManga,
        BigDecimal torax,
        BigDecimal ombro,
        BigDecimal quadril,
        BigDecimal coxa) {

    public static MedicaoResponse de(Medicao m) {
        return new MedicaoResponse(
                m.getId(),
                m.getData(),
                m.getCintura(),
                m.getEntrepernas(),
                m.getComprimentoManga(),
                m.getTorax(),
                m.getOmbro(),
                m.getQuadril(),
                m.getCoxa());
    }
}
