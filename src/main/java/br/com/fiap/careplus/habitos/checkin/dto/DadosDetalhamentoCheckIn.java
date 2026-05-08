package br.com.fiap.careplus.habitos.checkin.dto;

import br.com.fiap.careplus.habitos.checkin.domain.CheckInDiario;

import java.time.LocalDate;

public record DadosDetalhamentoCheckIn(
        Long id,
        Long inscricaoId,
        LocalDate dataCheckIn,
        Integer quantidadeRealizada,
        String observacao
) {
    public DadosDetalhamentoCheckIn(CheckInDiario checkIn) {
        this(
                checkIn.getId(),
                checkIn.getInscricao().getId(),
                checkIn.getDataCheckIn(),
                checkIn.getQuantidadeRealizada(),
                checkIn.getObservacao()
        );
    }
}