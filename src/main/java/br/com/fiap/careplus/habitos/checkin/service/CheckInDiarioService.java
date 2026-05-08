package br.com.fiap.careplus.habitos.checkin.service;

import br.com.fiap.careplus.habitos.checkin.domain.CheckInDiario;
import br.com.fiap.careplus.habitos.checkin.dto.DadosCadastroCheckIn;
import br.com.fiap.careplus.habitos.checkin.dto.DadosDetalhamentoCheckIn;
import br.com.fiap.careplus.habitos.checkin.dto.DadosListagemCheckIn;
import br.com.fiap.careplus.habitos.checkin.repository.CheckInDiarioRepository;
import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import br.com.fiap.careplus.habitos.inscricao.repository.InscricaoProgramaRepository;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;
import br.com.fiap.careplus.habitos.shared.exception.RegraDeNegocioException;
import br.com.fiap.careplus.habitos.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckInDiarioService {

    private final CheckInDiarioRepository repository;
    private final InscricaoProgramaRepository inscricaoRepository;

    @Transactional
    public DadosDetalhamentoCheckIn cadastrar(DadosCadastroCheckIn dados) {
        InscricaoPrograma inscricao = inscricaoRepository.findById(dados.inscricaoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Inscrição não encontrada."));

        if (inscricao.getStatus() == StatusInscricao.CANCELADA) {
            throw new RegraDeNegocioException("Não é permitido registrar check-in em inscrição cancelada.");
        }

        if (repository.existsByInscricaoIdAndDataCheckIn(inscricao.getId(), dados.dataCheckIn())) {
            throw new RegraDeNegocioException("Já existe check-in registrado para esta inscrição nesta data.");
        }

        CheckInDiario checkIn = CheckInDiario.builder()
                .inscricao(inscricao)
                .dataCheckIn(dados.dataCheckIn())
                .quantidadeRealizada(dados.quantidadeRealizada())
                .observacao(dados.observacao())
                .build();

        repository.save(checkIn);

        return new DadosDetalhamentoCheckIn(checkIn);
    }

    @Transactional(readOnly = true)
    public List<DadosListagemCheckIn> listarPorInscricao(Long inscricaoId) {
        if (!inscricaoRepository.existsById(inscricaoId)) {
            throw new RecursoNaoEncontradoException("Inscrição não encontrada.");
        }

        return repository.findAllByInscricaoIdOrderByDataCheckInAsc(inscricaoId)
                .stream()
                .map(DadosListagemCheckIn::new)
                .toList();
    }
}