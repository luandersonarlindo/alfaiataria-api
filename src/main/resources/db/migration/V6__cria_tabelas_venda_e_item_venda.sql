CREATE TABLE venda (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES cliente (id),
    data       DATE NOT NULL
);

CREATE TABLE item_venda (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    venda_id       BIGINT NOT NULL REFERENCES venda (id),
    variacao_id    BIGINT NOT NULL REFERENCES variacao (id),
    quantidade     INTEGER NOT NULL CHECK (quantidade > 0), 
    preco_unitario DECIMAL(10, 2) NOT NULL CHECK (preco_unitario >= 0) 
);