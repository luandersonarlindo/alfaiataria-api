# Alfaiataria API

Sistema de gestão para loja de moda social: venda de peça pronta com ajuste.
Projeto de **estudo** do Luan (back-end, system design, POO, SOLID).

## Como trabalhar comigo

- Responda em português.
- **Ensine, não entregue pronto.** Explique o conceito, dê um esqueleto com lacunas e deixe que eu escreva o código. Depois revise como em um code review.
- No máximo **um conceito novo e uma pergunta por mensagem**.
- Use a história do João (comprou um terno, a calça precisa de barra) como exemplo.
- Questione minhas decisões e aponte pontos cegos. Não concorde só para agradar.
- Não altere arquivos nem faça commit sem eu pedir.
- Nunca peça, mostre nem grave senhas em arquivos.

## Stack

- Java 21, Spring Boot 4.2.1, Maven
- PostgreSQL (Docker Compose no desenvolvimento, Neon em produção)
- Spring Web, Data JPA, Flyway, Validation, Docker Compose Support, DevTools, Lombok
- Depois: Spring Security com JWT, Testcontainers, springdoc, front simples em HTML/CSS/JS
- Pacote base: `br.com.alfaiataria`
- Arquitetura: monólito em camadas

Rodar: `./mvnw spring-boot:run` (o Docker precisa estar aberto). Teste: `GET /status`.

## Convenções

- Entidades: usar `@Getter` e construtor. **Não usar `@Data` nem `@Setter`** (quebraria a RN03).
- Dinheiro e medidas: `BigDecimal`. CPF e telefone: `String`, só dígitos; a máscara fica na tela.
- Records para DTOs, nunca para entidades. Optional só como retorno de busca.
- O banco muda apenas por migrations do Flyway.
- Commits no padrão `feat:`, `fix:`, `build:`, `docs:`.

## Modelo

| Classe | Atributos |
|---|---|
| Produto | id, nome, preco |
| Variacao | id, sku, cor, tamanho (String), estoque (Integer), versao (Long, `@Version`) |
| Cliente | id, nome, telefone, cpf (opcional) |
| Medicao | id, data, cintura, comprimentoPerna, comprimentoManga |
| Venda | id, data; método `calcularTotal()`, o total não é guardado |
| ItemVenda | id, quantidade, precoUnitario |
| OrdemAjuste | id, status (StatusOrdem), prazo (LocalDate), observacao |
| ItemAjuste | id |
| ServicoAjuste | id, nome (os serviços iniciais entram por migration, sem tela na v1) |
| Usuario | id, papeis; o restante será definido no módulo de segurança |

Ligações:

- Produto 1 - N Variacao
- Variacao 1 - 0..N ItemVenda
- Cliente 1 - 0..N Venda
- Cliente 1 - 0..N Medicao
- Venda 1 - N ItemVenda
- ItemVenda 1 - 0..N OrdemAjuste
- OrdemAjuste 1 - N ItemAjuste
- ServicoAjuste 1 - 0..N ItemAjuste
- Usuario 0..1 - 0..N OrdemAjuste (a ordem pode nascer sem costureira)

`StatusOrdem`: RECEBIDA, EM_AJUSTE, AGUARDANDO_PROVA, PRONTA, ENTREGUE, CANCELADA

## Regras de negócio

- RN01: a venda só é concluída se houver estoque de todas as variações.
- RN02: paletó e calça do mesmo terno podem ter tamanhos diferentes.
- RN03: transições permitidas:
  - RECEBIDA -> EM_AJUSTE
  - EM_AJUSTE -> AGUARDANDO_PROVA ou PRONTA
  - AGUARDANDO_PROVA -> PRONTA ou EM_AJUSTE
  - PRONTA -> ENTREGUE ou EM_AJUSTE
  - qualquer status antes de ENTREGUE -> CANCELADA
  - ENTREGUE e CANCELADA são finais
- RN04: uma nova medição não apaga a anterior.
- RN05: o preço da venda não muda se o preço do produto mudar depois.
- RN06: toda mudança de status guarda data, hora e usuário. Voltar para EM_AJUSTE conta como refação.
- RN07 (validar com lojista): cancelar a venda devolve as peças ao estoque, exceto as com ajuste iniciado.
- RN08: a pedido do cliente, as medidas são apagadas e o cadastro é anonimizado.
- RN09: cada peça tem a sua própria ordem e prazo.
- RN10: um usuário pode ter os papéis DONO, VENDEDOR e COSTUREIRA.
- RN11: um item de venda não pode ter mais ordens ativas do que a quantidade vendida.
- RN12 (validar com lojista): paletó e calça podem ser vendidos juntos ou separados.
- RN13 (proposta, ainda não confirmada por mim): só vai para EM_AJUSTE se houver costureira responsável.

## Decisões

- ADR-001: lock otimista com `@Version` no estoque. Em conflito, reler e tentar de novo; se acabou, responder `409`. Ter também `CHECK (estoque >= 0)`.
- Transação na venda: se uma peça falhar, nenhuma é baixada.
- Fora da versão 1: aluguel, sob medida, ajuste de roupa de fora, nota fiscal, e-commerce, entrega, margem de lucro.
- Candidato à versão 2: marcar ternos que só são vendidos fechados.

## Onde paramos

O `/status` funciona no computador e dentro do container. O deploy na Vercel está em andamento:

- `https://alfaiataria-api.vercel.app/status` responde o 404 **da própria Vercel** (`NOT_FOUND`), não o do Spring. O container não está sendo executado.
- Verificar: `Dockerfile` na raiz do repositório no GitHub; **Framework Preset = Container**; fazer Redeploy.
- Variáveis na Vercel: `SPRING_DATASOURCE_URL` (formato `jdbc:postgresql://HOST/BANCO?sslmode=require`), `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`, `PORT=8080`.
- Região das funções: `gru1`. Neon em São Paulo, conexão direta, sem pooling.

Próximo passo: primeira migration do Flyway e a entidade **Produto**.
Ordem dos módulos: produtos e estoque, clientes e medidas, vendas, ajustes, segurança, front-end.
