package br.com.fiap.careplus.habitos.beneficiario.dto;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;
import br.com.fiap.careplus.habitos.shared.dto.DadosEndereco;

public record DadosDetalhamentoBeneficiario(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone,
        DadosEndereco endereco,
        Boolean ativo
) {
    public DadosDetalhamentoBeneficiario(Beneficiario beneficiario) {
        this(
                beneficiario.getId(),
                beneficiario.getNome(),
                beneficiario.getEmail(),
                beneficiario.getCpf(),
                beneficiario.getTelefone(),
                DadosEndereco.deVo(beneficiario.getEndereco()),
                beneficiario.getAtivo()
        );
    }
}