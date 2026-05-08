package br.com.fiap.careplus.habitos.inscricao.dto;

import jakarta.validation.constraints.NotNull;

public record DadosCadastroInscricao(

        @NotNull(message = "Id do beneficiário é obrigatório")
        Long beneficiarioId,

        @NotNull(message = "Id do programa é obrigatório")
        Long programaId

) {
}