CREATE TABLE checkins_diarios (
                                  id BIGINT NOT NULL AUTO_INCREMENT,
                                  inscricao_id BIGINT NOT NULL,
                                  data_checkin DATE NOT NULL,
                                  quantidade_realizada INT NOT NULL,
                                  observacao VARCHAR(255),
                                  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                  CONSTRAINT pk_checkins_diarios PRIMARY KEY (id),
                                  CONSTRAINT fk_checkins_inscricao
                                      FOREIGN KEY (inscricao_id) REFERENCES inscricoes_programa(id)
);