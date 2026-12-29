ALTER TABLE medicao RENAME COLUMN comprimento_perna TO entrepernas;

ALTER TABLE medicao ADD COLUMN torax DECIMAL(5, 2) CHECK (torax > 0);
ALTER TABLE medicao ADD COLUMN ombro DECIMAL(5, 2) CHECK (torax > 0);
ALTER TABLE medicao ADD COLUMN quadril DECIMAL(5, 2) CHECK (torax > 0);
ALTER TABLE medicao ADD COLUMN coxa DECIMAL(5, 2) CHECK (torax > 0);
