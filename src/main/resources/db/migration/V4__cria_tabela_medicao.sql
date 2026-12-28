CREATE TABLE medicao (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES cliente (id),
    data       DATE NOT NULL,
    cintura   DECIMAL(5, 2) CHECK (cintura > 0),
    comprimento_perna DECIMAL(5, 2) CHECK (comprimento_perna > 0),
    comprimento_manga    DECIMAL(5, 2) CHECK (comprimento_manga > 0)
);