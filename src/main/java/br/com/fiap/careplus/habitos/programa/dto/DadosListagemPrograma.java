package br.com.fiap.careplus.habitos.programa.dto;

import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import br.com.fiap.careplus.habitos.shared.enums.CategoriaPrograma;

public record DadosListagemPrograma(
        Long id,
        String titulo,
        CategoriaPrograma categoria,
        Integer duracaoEmDias,
        Integer metaDiaria,
        Boolean ativo
) {
    public DadosListagemPrograma(ProgramaBemEstar programa) {
        this(
                programa.getId(),
                programa.getTitulo(),
                programa.getCategoria(),
                programa.getDuracaoEmDias(),
                programa.getMetaDiaria(),
                programa.getAtivo()
        );
    }
}