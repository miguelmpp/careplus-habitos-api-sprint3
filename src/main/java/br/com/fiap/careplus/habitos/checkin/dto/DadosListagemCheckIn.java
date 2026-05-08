package br.com.fiap.careplus.habitos.checkin.dto;

import br.com.fiap.careplus.habitos.checkin.domain.CheckInDiario;

import java.time.LocalDate;

public record DadosListagemCheckIn(
        Long id,
        LocalDate dataCheckIn,
        Integer quantidadeRealizada,
        String observacao
) {
    public DadosListagemCheckIn(CheckInDiario checkIn) {
        this(
                checkIn.getId(),
                checkIn.getDataCheckIn(),
                checkIn.getQuantidadeRealizada(),
                checkIn.getObservacao()
        );
    }
}