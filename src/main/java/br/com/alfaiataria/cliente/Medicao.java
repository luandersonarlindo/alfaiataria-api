package br.com.alfaiataria.cliente;

import java.math.BigDecimal;
import java.time.LocalDate;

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

    private BigDecimal comprimentoPerna;

    private BigDecimal comprimentoManga;

    public Medicao(Cliente cliente, LocalDate data, BigDecimal cintura,
            BigDecimal comprimentoPerna, BigDecimal comprimentoManga) {
        if (cintura == null && comprimentoPerna == null && comprimentoManga == null) {
            throw new RegraDeNegocioException("Informe pelo menos uma medida");
        }

        this.cliente = cliente;
        this.data = data;
        this.cintura = cintura;
        this.comprimentoPerna = comprimentoPerna;
        this.comprimentoManga = comprimentoManga;
    }
}
