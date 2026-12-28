CREATE TABLE variacao (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    produto_id BIGINT NOT NULL REFERENCES produto (id),
    sku        VARCHAR(50) NOT NULL UNIQUE,
    cor        VARCHAR(50) NOT NULL,
    tamanho    VARCHAR(50) NOT NULL,
    estoque    INT NOT NULL CHECK (estoque >= 0),
    versao     BIGINT NOT NULL DEFAULT 0,
    UNIQUE (produto_id, cor, tamanho)
);