package br.com.fiap.careplus.habitos.inscricao.dto;

import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;

import java.time.LocalDateTime;

public record DadosDetalhamentoInscricao(
        Long id,
        Long beneficiarioId,
        String nomeBeneficiario,
        Long programaId,
        String tituloPrograma,
        LocalDateTime dataInscricao,
        StatusInscricao status
) {
    public DadosDetalhamentoInscricao(InscricaoPrograma inscricao) {
        this(
                inscricao.getId(),
                inscricao.getBeneficiario().getId(),
                inscricao.getBeneficiario().getNome(),
                inscricao.getPrograma().getId(),
                inscricao.getPrograma().getTitulo(),
                inscricao.getDataInscricao(),
                inscricao.getStatus()
        );
    }
}