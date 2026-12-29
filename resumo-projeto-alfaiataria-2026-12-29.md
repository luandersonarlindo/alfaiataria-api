# Projeto Alfaiataria: resumo da conversa

Atualizado em 29/12/2026, 14h50 (Recife). Resumo para continuar o estudo em outra sessão, sem depender do histórico.

## O projeto

Sistema de gestão para loja de moda social: venda de peça pronta com ajuste. É um projeto de estudo do Luan (back-end, system design, POO, SOLID).

- Java 21, Spring Boot 4.2.1, Maven, PostgreSQL, Flyway, JPA, Lombok
- Pacote base: `br.com.alfaiataria`. Monólito em camadas
- O código está só no computador do Luan, em `alfaiataria-api`

## Como trabalhar

- Em português. Ensinar, e não entregar pronto: esqueleto com lacunas, Luan escreve, Claude revisa.
- Um conceito novo e uma pergunta por mensagem. Exemplo recorrente: a calça do João.
- Questionar as decisões e apontar pontos cegos.
- Não alterar arquivos nem fazer commit sem pedido.

## Situação dos módulos

| Módulo | Situação |
|---|---|
| Produto e estoque | Pronto |
| Cliente e medições | Pronto (banco na V5) |
| **Venda** | **Em andamento** |
| Ajustes, segurança, front-end | Não iniciados |

## Decisões de hoje

- Toda venda exige cliente cadastrado (`cliente_id NOT NULL`), mesmo de uma peça só. Proposta como RN15, a validar com lojista.
- O preço vem do banco, copiado para o item, e nunca de quem chama a API (RN05).
- O total não é guardado: `calcularTotal()` soma os itens.
- A `Venda` cria e salva os seus itens (`cascade`).

## Onde paramos: módulo Venda

**Migration V6** (`venda` e `item_venda`): SQL escrito e revisado. Falta o Luan confirmar que:

- acrescentou `CHECK (quantidade > 0)` e `CHECK (preco_unitario >= 0)`;
- rodou e viu `now at version v6`.

**`Venda.java`**: correta. Receberá a baixa no estoque (item 3 abaixo).

**`ItemVenda.java`**, a corrigir:

1. O atributo `venda` está com `@JoinColumn(name = "variacao_id")`. O certo é `venda_id`.
2. Falta o atributo `variacao`, com `@ManyToOne` e `@JoinColumn(name = "variacao_id")`, guardado no construtor.
3. Tirar o `variacao.darBaixa(quantidade)` do construtor e colocar no começo de `Venda.adicionarItem`.

## Próximos passos

1. Fazer as três correções.
2. Criar `VendaTest`: João compra 1 paletó de 499,90 e 2 calças de 199,90. Conferir o total e o estoque de cada peça.
3. Responder: o que acontece com o estoque se alguém vender -2 calças? Olhar o `darBaixa`.
4. Depois: `VendaRepository`, serviço com transação, `POST /vendas` e o conflito do lock otimista (ADR-001).

## Pendências

- `darBaixa` lançava `IllegalStateException`, que viraria erro 500 na API. Trocar por uma exceção tratada quando o endpoint for criado, e ajustar o `VariacaoTest`.
- Ombro, quadril e coxa: nenhum serviço usa essas medidas (contraria o RNF03). Proposta: decidir no módulo de Ajustes.
- Documento 2: acrescentar a RN15.
- Problema e regras ainda não foram validados com lojista ou costureira.

## Documentos

Visão, Glossário e regras, Requisitos, Atributos e ADR-001 estão na Biblioteca do projeto, na pasta "Projeto de gestão para loja de moda".
