CREATE TABLE inscricoes_programa (
                                     id BIGINT NOT NULL AUTO_INCREMENT,
                                     beneficiario_id BIGINT NOT NULL,
                                     programa_id BIGINT NOT NULL,
                                     data_inscricao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     status VARCHAR(20) NOT NULL,
                                     created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     CONSTRAINT pk_inscricoes_programa PRIMARY KEY (id),
                                     CONSTRAINT fk_inscricoes_beneficiario
                                         FOREIGN KEY (beneficiario_id) REFERENCES beneficiarios(id),
                                     CONSTRAINT fk_inscricoes_programa
                                         FOREIGN KEY (programa_id) REFERENCES programas_bem_estar(id)
);