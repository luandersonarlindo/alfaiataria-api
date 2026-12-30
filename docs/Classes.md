# Classes da Alfaiataria API

Retrato do código em 29/12/2026, no commit `9d82891`. Os caminhos partem de `br.com.alfaiataria`.

## Visão geral

| Pacote | Classes | Assunto |
|---|---|---|
| (raiz) | `AlfaiatariaApiApplication`, `StatusController` | Início da aplicação e verificação |
| `erro` | `RegraDeNegocioException`, `EstoqueInsuficienteException`, `TratadorDeErros` | Erros da API |
| `produto` | `Produto`, `Variacao`, repositórios, controllers, DTOs | Catálogo e estoque |
| `cliente` | `Cliente`, `Medicao`, repositórios, controllers, DTOs | Clientes e medidas |
| `venda` | `Venda`, `ItemVenda`, repositório, serviço, controller, DTOs | Registro de vendas |

Camadas usadas até aqui:

- **Controller:** recebe a requisição HTTP e devolve a resposta.
- **Service:** coordena a operação e define a transação.
- **Entidade:** guarda os dados e as regras; vira tabela no banco.
- **Repository:** busca e salva entidades.
- **DTO (`record`):** formato do que entra (`...Request`) e do que sai (`...Response`).

Só a venda tem camada de serviço, porque altera várias tabelas em uma operação. Nos demais pacotes, os controllers usam os repositórios diretamente. As convenções estão no Documento 4.

## Raiz

### `AlfaiatariaApiApplication`

Ponto de entrada. O `main` chama `SpringApplication.run`, e `@SpringBootApplication` liga a configuração automática e a busca de componentes a partir deste pacote.

### `StatusController`

`GET /status` devolve um texto fixo. Serve para saber se a aplicação está no ar.

## Pacote `erro`

### `RegraDeNegocioException`

Exceção não verificada (`RuntimeException`) para quando uma regra do negócio é violada. Recebe a mensagem que o cliente da API vai ler. É usada pela `Medicao` e pelo `VendaService`.

Ainda contém o método `regraDeNegocio`, que não é usado e pode ser removido.

### `EstoqueInsuficienteException`

Estende `RegraDeNegocioException` e informa o SKU da peça em falta. É lançada por `Variacao.darBaixa` (RN01).

### `TratadorDeErros`

`@RestControllerAdvice`: converte exceções de todos os controllers em respostas no formato `ProblemDetail`.

| Exceção | Resposta |
|---|---|
| `DataIntegrityViolationException` (ex.: SKU ou CPF repetido) | 409, "Dados em conflito" |
| `RegraDeNegocioException` | 400, com a mensagem da exceção |
| `EstoqueInsuficienteException` | 409, com a mensagem da exceção |
| `ObjectOptimisticLockingFailureException` | 409, conflito entre vendas simultâneas (ADR-001) |

O Spring escolhe o tratador mais específico, por isso a falta de estoque responde 409, e não 400.

## Pacote `produto`

### `Produto` (entidade)

O modelo do catálogo, como "Paletó Slim".

- Atributos: `id`, `nome`, `preco` (`BigDecimal`).
- O construtor recebe nome e preço. Não há setters.
- O construtor vazio é `protected`, exigido pelo JPA.

### `Variacao` (entidade)

A peça que de fato tem estoque: um produto em uma cor e um tamanho.

- Atributos: `id`, `produto`, `sku`, `cor`, `tamanho`, `estoque`, `versao`.
- `produto` é `@ManyToOne` com carregamento `LAZY`.
- `versao`, com `@Version`, faz o lock otimista (ADR-001): se duas gravações disputarem a mesma peça, a segunda falha.
- `darBaixa(quantidade)`: recusa quantidade menor ou igual a zero (`IllegalArgumentException`) e maior que o estoque (`EstoqueInsuficienteException`); senão, subtrai.
- `darEntrada(quantidade)`: recusa quantidade menor ou igual a zero; senão, soma.

### `ProdutoRepository`

Interface que estende `JpaRepository`. O Spring cria a implementação.

### `VariacaoRepository`

Como o anterior, mais `findByProdutoId`, cuja consulta o Spring monta a partir do nome do método.

### `ProdutoController`

| Endpoint | O que faz |
|---|---|
| `GET /produtos` | Lista os produtos |
| `POST /produtos` | Cria um produto (201) |
| `GET /produtos/{id}` | Busca um produto (404 se não existir) |

Devolve a própria entidade `Produto`, sem DTO de resposta.

### `VariacaoController`

| Endpoint | O que faz |
|---|---|
| `POST /produtos/{produtoId}/variacoes` | Cria uma variação (201) |
| `POST /variacoes/{id}/entradas` | Dá entrada no estoque |
| `GET /produtos/{produtoId}/variacoes` | Lista as variações do produto |

Responde 404 quando o produto ou a variação não existe.

### DTOs

| Record | Campos e validações |
|---|---|
| `CriarProdutoRequest` | `nome` obrigatório; `preco` obrigatório, zero ou mais |
| `CriarVariacaoRequest` | `sku`, `cor`, `tamanho` obrigatórios; `estoque` obrigatório, zero ou mais |
| `EntradaEstoqueRequest` | `quantidade` obrigatória, zero ou mais |
| `VariacaoResponse` | `id`, `sku`, `cor`, `tamanho`, `estoque`; o método `de` converte a entidade |

## Pacote `cliente`

### `Cliente` (entidade)

Atributos: `id`, `nome`, `telefone`, `cpf` (opcional). Telefone e CPF são `String`, só com dígitos.

### `Medicao` (entidade)

As medidas de um cliente em uma data. Cada medição é um registro novo, e o histórico é preservado (RN04).

- Atributos: `id`, `cliente`, `data`, `cintura`, `entrepernas`, `comprimentoManga`, `torax`, `ombro`, `quadril`, `coxa`.
- O construtor exige pelo menos uma medida; sem nenhuma, lança `RegraDeNegocioException`.

### `ClienteRepository`

`JpaRepository` de `Cliente`, sem métodos próprios.

### `MedicaoRepository`

Tem `findByClienteIdOrderByDataDescIdDesc`: as medições do cliente, da mais recente para a mais antiga.

### `ClienteController`

| Endpoint | O que faz |
|---|---|
| `POST /clientes` | Cadastra um cliente (201) |
| `GET /clientes/{id}` | Busca um cliente |

### `MedicaoController`

| Endpoint | O que faz |
|---|---|
| `POST /clientes/{clienteId}/medicoes` | Registra uma medição com a data de hoje (201) |
| `GET /clientes/{clienteId}/medicoes` | Devolve o histórico |

Responde 404 quando o cliente não existe.

### DTOs

| Record | Campos e validações |
|---|---|
| `CriarClienteRequest` | `nome` obrigatório; `telefone` obrigatório, 11 dígitos; `cpf` opcional, 11 dígitos |
| `CriarMedicaoRequest` | As sete medidas, todas opcionais e positivas |
| `ClienteResponse` | `id`, `nome`, `telefone`, `cpf` |
| `MedicaoResponse` | `id`, `data` e as sete medidas; o método `de` converte a entidade |

## Pacote `venda`

### `Venda` (entidade)

A compra de um cliente. Visível apenas dentro do pacote `venda`.

- Atributos: `id`, `cliente`, `data`, `itens`.
- `itens` é `@OneToMany` com `cascade`: salvar a venda salva os itens.
- `adicionarItem(variacao, quantidade)`: dá baixa no estoque, copia o preço atual do produto (RN05) e cria o item. Se a baixa falhar, o item não é criado.
- `calcularTotal()`: soma preço × quantidade de cada item. O total não é guardado.

Uma falha em um item não desfaz as baixas anteriores na memória. Quem garante que nada seja gravado é a transação do `VendaService`.

### `ItemVenda` (entidade)

Uma linha da venda.

- Atributos: `id`, `variacao`, `venda`, `quantidade`, `precoUnitario`.
- O construtor só guarda os valores e é visível apenas no pacote, para que o item seja criado pela `Venda`.

### `VendaRepository`

`JpaRepository` de `Venda`, sem métodos próprios. Os itens são salvos por `cascade`, por isso não há `ItemVendaRepository`.

### `VendaService`

`registrar(dados)`, com `@Transactional`: busca o cliente e as variações, chama `adicionarItem` para cada item e salva a venda. Se algo falhar, a transação é desfeita e nenhuma peça é baixada (RN01).

Cliente ou variação inexistente lança `RegraDeNegocioException`. O estoque é gravado sem `save` explícito, porque o Hibernate detecta a alteração na `Variacao` durante a transação.

### `VendaController`

| Endpoint | O que faz |
|---|---|
| `POST /vendas` | Registra uma venda (201) |

### DTOs

| Record | Campos e validações |
|---|---|
| `CriarVendaRequest` | `clienteId` obrigatório; `itens` com pelo menos um item, cada um validado |
| `ItemVendaRequest` | `variacaoId` obrigatório; `quantidade` obrigatória, maior que zero |
| `VendaResponse` | `id`, `data`, `total`; o método `de` converte a entidade |

O preço não faz parte do pedido (RN05).

## Testes

| Classe | Teste | O que confere |
|---|---|---|
| `AlfaiatariaApiApplicationTests` | `contextLoads` | A aplicação inteira sobe (precisa do banco) |
| `MedicaoTest` | `deveAceitarSoACintura` | Uma única medida basta |
| | `deveRecusarMedicaoSemNenhumaMedida` | Medição vazia é recusada |
| `VariacaoTest` | `deveVenderAUltimaPeca` | A baixa pode zerar o estoque |
| | `naoDeveVenderMaisDoQueTem` | Recusa e mantém o estoque |
| | `deveAumentarOEstoqueNaEntrada` | Apesar do nome, testa uma baixa |
| `VendaTest` | `deveSomarOTotalEBaixarOEstoque` | Total de 899,70 e estoques 9 e 8 |
| | `naoDeveVenderQuantidadeNegativa` | Recusa -2 sem mudar estoque nem total |
| `VendaSimultaneaTest` | `deveVenderAUltimaPecaUmaUnicaVez` | Duas vendas simultâneas: uma concluída, uma recusada, estoque zero (precisa do banco) |

`MedicaoTest` está no pacote `clientes` (plural), diferente do pacote da classe testada.

## Banco de dados

O Hibernate está com `ddl-auto=validate`: ele confere as tabelas, e quem as altera é o Flyway.

| Migration | O que faz |
|---|---|
| V1 | Cria `produto` |
| V2 | Cria `variacao`, com SKU único e `estoque >= 0` |
| V3 | Cria `cliente`, com CPF único |
| V4 | Cria `medicao` |
| V5 | Renomeia para `entrepernas` e acrescenta tórax, ombro, quadril e coxa |
| V6 | Cria `venda` e `item_venda` |

## Problemas conhecidos

| Onde | Problema | Efeito |
|---|---|---|
| Migration V5 | Os `CHECK` de `ombro`, `quadril` e `coxa` testam `torax` | O banco aceita valores negativos nessas três colunas. A correção pede uma migration nova, sem editar a V5 |
| `ClienteController`, busca por id | Lança `RuntimeException` | Cliente inexistente responde 500, e não 404 |
| `EntradaEstoqueRequest` | Aceita zero, que o `darEntrada` recusa | Entrada de zero responde 500 |
| `VariacaoTest` | Nenhum teste chama `darEntrada` | A entrada de estoque está sem teste |
| `RegraDeNegocioException` | Método `regraDeNegocio` sem uso | Código morto |
| `VendaSimultaneaTest` | Grava no banco de desenvolvimento | Cada execução deixa um cliente, um produto e uma venda de teste. Será resolvido com o Testcontainers |
