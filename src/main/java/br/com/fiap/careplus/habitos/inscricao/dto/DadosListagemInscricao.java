package br.com.fiap.careplus.habitos.inscricao.dto;

import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;

import java.time.LocalDateTime;

public record DadosListagemInscricao(
        Long id,
        String nomeBeneficiario,
        String tituloPrograma,
        LocalDateTime dataInscricao,
        StatusInscricao status
) {
    public DadosListagemInscricao(InscricaoPrograma inscricao) {
        this(
                inscricao.getId(),
                inscricao.getBeneficiario().getNome(),
                inscricao.getPrograma().getTitulo(),
                inscricao.getDataInscricao(),
                inscricao.getStatus()
        );
    }
}