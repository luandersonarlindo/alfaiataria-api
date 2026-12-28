package br.com.alfaiataria.produto;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "variacao")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Variacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id") // a coluna da chave estrangeira
    private Produto produto;

    private String sku;
    private String cor;
    private String tamanho;
    private Integer estoque;

    @Version // a anotação do lock otimista
    private Long versao;

    public Variacao(Produto produto, String sku, String cor,
            String tamanho, Integer estoque) {
        this.produto = produto;
        this.sku = sku;
        this.cor = cor;
        this.tamanho = tamanho;
        this.estoque = estoque;
    }
}