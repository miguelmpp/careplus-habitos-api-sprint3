package br.com.fiap.careplus.habitos.programa.dto;

import br.com.fiap.careplus.habitos.shared.enums.CategoriaPrograma;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoPrograma(

        @NotNull(message = "Id é obrigatório")
        Long id,

        @NotBlank(message = "Título é obrigatório")
        @Size(max = 120, message = "Título deve ter no máximo 120 caracteres")
        String titulo,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotNull(message = "Categoria é obrigatória")
        CategoriaPrograma categoria,

        @NotNull(message = "Duração em dias é obrigatória")
        @Positive(message = "Duração em dias deve ser maior que zero")
        Integer duracaoEmDias,

        @NotNull(message = "Meta diária é obrigatória")
        @Positive(message = "Meta diária deve ser maior que zero")
        Integer metaDiaria

) {
}