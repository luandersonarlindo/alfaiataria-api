package br.com.alfaiataria.cliente;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.stream.Stream;

import br.com.alfaiataria.erro.RegraDeNegocioException;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "medicao")
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Medicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private LocalDate data;

    private BigDecimal cintura;

    private BigDecimal entrepernas;

    private BigDecimal comprimentoManga;

    private BigDecimal torax;

    private BigDecimal ombro;

    private BigDecimal quadril;

    private BigDecimal coxa;

    public Medicao(Cliente cliente, LocalDate data, BigDecimal cintura,
            BigDecimal entrepernas, BigDecimal comprimentoManga, BigDecimal torax, BigDecimal ombro, BigDecimal quadril,
            BigDecimal coxa) {
        if (Stream.of(cintura, entrepernas, comprimentoManga, torax, ombro, quadril, coxa)
                .allMatch(Objects::isNull)) {
            throw new RegraDeNegocioException("Informe pelo menos uma medida");
        }

        this.cliente = cliente;
        this.data = data;
        this.cintura = cintura;
        this.entrepernas = entrepernas;
        this.comprimentoManga = comprimentoManga;
        this.torax = torax;
        this.ombro = ombro;
        this.quadril = quadril;
        this.coxa = coxa;
    }
}
