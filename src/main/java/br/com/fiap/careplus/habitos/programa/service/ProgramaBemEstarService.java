package br.com.fiap.careplus.habitos.programa.service;

import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import br.com.fiap.careplus.habitos.programa.dto.DadosAtualizacaoPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosCadastroPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosDetalhamentoPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosListagemPrograma;
import br.com.fiap.careplus.habitos.programa.repository.ProgramaBemEstarRepository;
import br.com.fiap.careplus.habitos.shared.exception.RegraDeNegocioException;
import br.com.fiap.careplus.habitos.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProgramaBemEstarService {

    private final ProgramaBemEstarRepository repository;

    @Transactional
    public DadosDetalhamentoPrograma cadastrar(DadosCadastroPrograma dados) {
        ProgramaBemEstar programa = ProgramaBemEstar.builder()
                .titulo(dados.titulo())
                .descricao(dados.descricao())
                .categoria(dados.categoria())
                .duracaoEmDias(dados.duracaoEmDias())
                .metaDiaria(dados.metaDiaria())
                .ativo(true)
                .build();

        repository.save(programa);

        return new DadosDetalhamentoPrograma(programa);
    }

    public Page<DadosListagemPrograma> listar(Pageable pageable) {
        return repository.findAllByAtivoTrue(pageable).map(DadosListagemPrograma::new);
    }

    public DadosDetalhamentoPrograma detalhar(Long id) {
        ProgramaBemEstar programa = buscarPorId(id);
        return new DadosDetalhamentoPrograma(programa);
    }

    @Transactional
    public DadosDetalhamentoPrograma atualizar(DadosAtualizacaoPrograma dados) {
        ProgramaBemEstar programa = buscarPorId(dados.id());

        if (!programa.getAtivo()) {
            throw new RegraDeNegocioException("Programa inativo não pode ser atualizado.");
        }

        programa.atualizarInformacoes(
                dados.titulo(),
                dados.descricao(),
                dados.categoria(),
                dados.duracaoEmDias(),
                dados.metaDiaria()
        );

        return new DadosDetalhamentoPrograma(programa);
    }

    @Transactional
    public void inativar(Long id) {
        ProgramaBemEstar programa = buscarPorId(id);

        if (!programa.getAtivo()) {
            throw new RegraDeNegocioException("Programa já está inativo.");
        }

        programa.inativar();
    }

    private ProgramaBemEstar buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Programa não encontrado."));
    }
}