package br.com.fiap.careplus.habitos.programa.dto;

import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import br.com.fiap.careplus.habitos.shared.enums.CategoriaPrograma;

public record DadosDetalhamentoPrograma(
        Long id,
        String titulo,
        String descricao,
        CategoriaPrograma categoria,
        Integer duracaoEmDias,
        Integer metaDiaria,
        Boolean ativo
) {
    public DadosDetalhamentoPrograma(ProgramaBemEstar programa) {
        this(
                programa.getId(),
                programa.getTitulo(),
                programa.getDescricao(),
                programa.getCategoria(),
                programa.getDuracaoEmDias(),
                programa.getMetaDiaria(),
                programa.getAtivo()
        );
    }
}