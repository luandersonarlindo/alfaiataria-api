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

## Documentos de origem

Cada informação tem um único documento de origem, em `docs/`. Consulte-o em vez de repetir o conteúdo aqui.

| Assunto | Documento |
|---|---|
| Problema, objetivo e escopo | Documento 1: Visão |
| Regras de negócio (RN01 a RN17) | Documento 2: Glossário e regras |
| Requisitos e critérios de aceite | Documento 3: Requisitos |
| Camadas, convenções e contrato da API | Documento 4: Arquitetura e convenções |
| Atributos e ligações | Atributos e diagrama de classes |
| Concorrência no estoque | ADR-001 |
| Código existente | Classes.md |

Itens marcados com [PROPOSTA] ainda não foram confirmados por mim.

## Decisões

- ADR-001: lock otimista com `@Version` no estoque, com `CHECK (estoque >= 0)` no banco. No conflito, avisar com `409`, sem repetir a venda sozinho (decidido em 29/12/2026).
- Transação na venda: se uma peça falhar, nenhuma é baixada.
- Fora da versão 1: aluguel, sob medida, ajuste de roupa de fora, nota fiscal, e-commerce, entrega, margem de lucro.
- Versão 1: API funcional, sem telas. Versão 3: front-end conectado à API (decidido em 29/12/2026).
- Versão 2: cancelamento de venda (RF12), exclusão de dados (RF14) e relatório completo por costureira (RF13). A versão 1 traz só o percentual de atrasos (RF15).
- Em 01/01/2027, as telas desenhadas acrescentaram RF16 a RF19 à versão 1 e RF20 à versão 2. As regras novas seguem como [PROPOSTA] até a entrevista.
- Candidato à versão 2: marcar ternos que só são vendidos fechados.

## Onde paramos

A situação dos módulos e os próximos passos estão no README.

O deploy na Vercel estava em andamento na última anotação; confirmar antes de assumir:

- `https://alfaiataria-api.vercel.app/status` responde o 404 **da própria Vercel** (`NOT_FOUND`), não o do Spring. O container não está sendo executado.
- Verificar: `Dockerfile` na raiz do repositório no GitHub; **Framework Preset = Container**; fazer Redeploy.
- Variáveis na Vercel: `SPRING_DATASOURCE_URL` (formato `jdbc:postgresql://HOST/BANCO?sslmode=require`), `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`, `PORT=8080`.
- Região das funções: `gru1`. Neon em São Paulo, conexão direta, sem pooling.

Ordem dos módulos: produtos e estoque, clientes e medidas, vendas, usuário (entidade e papéis), ajustes, login e permissões. Front-end na versão 3.
