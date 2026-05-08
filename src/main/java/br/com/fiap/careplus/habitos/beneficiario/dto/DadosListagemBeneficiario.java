package br.com.fiap.careplus.habitos.beneficiario.dto;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;

public record DadosListagemBeneficiario(
        Long id,
        String nome,
        String email,
        String cpf,
        Boolean ativo
) {
    public DadosListagemBeneficiario(Beneficiario beneficiario) {
        this(
                beneficiario.getId(),
                beneficiario.getNome(),
                beneficiario.getEmail(),
                beneficiario.getCpf(),
                beneficiario.getAtivo()
        );
    }
}