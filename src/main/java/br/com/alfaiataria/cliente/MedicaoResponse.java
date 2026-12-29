package br.com.alfaiataria.cliente;

public record MedicaoResponse(
        Long id,
        String data,
        String cintura,
        String entrepernas,
        String comprimentoManga,
        String torax,
        String ombro,
        String quadril,
        String coxa) {
    public static MedicaoResponse de(Medicao m) {
        return new MedicaoResponse(
                m.getId(),
                m.getData().toString(),
                m.getCintura() != null ? m.getCintura().toString() : null,
                m.getEntrepernas() != null ? m.getEntrepernas().toString() : null,
                m.getComprimentoManga() != null ? m.getComprimentoManga().toString() : null,
                m.getTorax() != null ? m.getTorax().toString() : null,
                m.getOmbro() != null ? m.getOmbro().toString() : null,
                m.getQuadril() != null ? m.getQuadril().toString() : null,
                m.getCoxa() != null ? m.getCoxa().toString() : null);
    }
}
