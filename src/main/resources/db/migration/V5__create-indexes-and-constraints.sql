ALTER TABLE checkins_diarios
    ADD CONSTRAINT uk_checkin_unico_por_dia UNIQUE (inscricao_id, data_checkin);