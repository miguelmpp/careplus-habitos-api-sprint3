package br.com.fiap.careplus.habitos.inscricao.dto;

import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;

public record DadosProgressoInscricao(
        Long inscricaoId,
        String nomeBeneficiario,
        String tituloPrograma,
        Integer duracaoEmDias,
        Long totalCheckins,
        Double percentualConclusao,
        StatusInscricao status
) {
}