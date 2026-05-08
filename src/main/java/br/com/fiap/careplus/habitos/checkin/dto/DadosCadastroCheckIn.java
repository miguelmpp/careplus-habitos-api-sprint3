package br.com.fiap.careplus.habitos.checkin.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record DadosCadastroCheckIn(

        @NotNull(message = "Id da inscrição é obrigatório")
        Long inscricaoId,

        @NotNull(message = "Data do check-in é obrigatória")
        LocalDate dataCheckIn,

        @NotNull(message = "Quantidade realizada é obrigatória")
        @Positive(message = "Quantidade realizada deve ser maior que zero")
        Integer quantidadeRealizada,

        @Size(max = 255, message = "Observação deve ter no máximo 255 caracteres")
        String observacao

) {
}