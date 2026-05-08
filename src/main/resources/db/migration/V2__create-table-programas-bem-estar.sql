CREATE TABLE programas_bem_estar (
                                     id BIGINT NOT NULL AUTO_INCREMENT,
                                     titulo VARCHAR(120) NOT NULL,
                                     descricao TEXT NOT NULL,
                                     categoria VARCHAR(30) NOT NULL,
                                     duracao_em_dias INT NOT NULL,
                                     meta_diaria INT NOT NULL,
                                     ativo BOOLEAN NOT NULL DEFAULT TRUE,
                                     created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     CONSTRAINT pk_programas_bem_estar PRIMARY KEY (id)
);