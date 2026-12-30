ALTER TABLE medicao DROP CONSTRAINT medicao_torax_check1;
ALTER TABLE medicao DROP CONSTRAINT medicao_torax_check2;
ALTER TABLE medicao DROP CONSTRAINT medicao_torax_check3;

ALTER TABLE medicao ADD CONSTRAINT medicao_ombro_check CHECK (ombro > 0);
ALTER TABLE medicao ADD CONSTRAINT medicao_quadril_check CHECK (quadril > 0);
ALTER TABLE medicao ADD CONSTRAINT medicao_coxa_check CHECK (coxa > 0);