package br.com.fiap.careplus.habitos.inscricao.service;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;
import br.com.fiap.careplus.habitos.beneficiario.repository.BeneficiarioRepository;
import br.com.fiap.careplus.habitos.checkin.repository.CheckInDiarioRepository;
import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import br.com.fiap.careplus.habitos.inscricao.dto.*;
import br.com.fiap.careplus.habitos.inscricao.repository.InscricaoProgramaRepository;
import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import br.com.fiap.careplus.habitos.programa.repository.ProgramaBemEstarRepository;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;
import br.com.fiap.careplus.habitos.shared.exception.RegraDeNegocioException;
import br.com.fiap.careplus.habitos.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InscricaoProgramaService {

    private final InscricaoProgramaRepository inscricaoRepository;
    private final BeneficiarioRepository beneficiarioRepository;
    private final ProgramaBemEstarRepository programaRepository;
    private final CheckInDiarioRepository checkInRepository;

    @Transactional
    public DadosDetalhamentoInscricao cadastrar(DadosCadastroInscricao dados) {
        Beneficiario beneficiario = beneficiarioRepository.findById(dados.beneficiarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Beneficiário não encontrado."));

        ProgramaBemEstar programa = programaRepository.findById(dados.programaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Programa não encontrado."));

        if (!beneficiario.getAtivo()) {
            throw new RegraDeNegocioException("Beneficiário inativo não pode se inscrever em programas.");
        }

        if (!programa.getAtivo()) {
            throw new RegraDeNegocioException("Programa inativo não aceita inscrições.");
        }

        if (inscricaoRepository.existsByBeneficiarioIdAndProgramaIdAndStatus(
                beneficiario.getId(),
                programa.getId(),
                StatusInscricao.ATIVA
        )) {
            throw new RegraDeNegocioException("Já existe inscrição ativa deste beneficiário para este programa.");
        }

        InscricaoPrograma inscricao = InscricaoPrograma.builder()
                .beneficiario(beneficiario)
                .programa(programa)
                .status(StatusInscricao.ATIVA)
                .build();

        inscricaoRepository.save(inscricao);

        return new DadosDetalhamentoInscricao(inscricao);
    }

    @Transactional(readOnly = true)
    public Page<DadosListagemInscricao> listar(Pageable pageable) {
        return inscricaoRepository.findAll(pageable).map(DadosListagemInscricao::new);
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoInscricao detalhar(Long id) {
        return new DadosDetalhamentoInscricao(buscarPorId(id));
    }

    @Transactional
    public DadosDetalhamentoInscricao cancelar(Long id, DadosCancelamentoInscricao dados) {
        InscricaoPrograma inscricao = buscarPorId(id);

        if (inscricao.getStatus() == StatusInscricao.CANCELADA) {
            throw new RegraDeNegocioException("Inscrição já está cancelada.");
        }

        inscricao.cancelar();

        return new DadosDetalhamentoInscricao(inscricao);
    }

    @Transactional(readOnly = true)
    public DadosProgressoInscricao consultarProgresso(Long id) {
        InscricaoPrograma inscricao = buscarPorId(id);

        long totalCheckins = checkInRepository.countByInscricaoId(id);
        int duracao = inscricao.getPrograma().getDuracaoEmDias();

        double percentual = duracao > 0 ? (totalCheckins * 100.0) / duracao : 0.0;
        percentual = Math.min(percentual, 100.0);
        percentual = Math.round(percentual * 100.0) / 100.0;

        return new DadosProgressoInscricao(
                inscricao.getId(),
                inscricao.getBeneficiario().getNome(),
                inscricao.getPrograma().getTitulo(),
                inscricao.getPrograma().getDuracaoEmDias(),
                totalCheckins,
                percentual,
                inscricao.getStatus()
        );
    }

    private InscricaoPrograma buscarPorId(Long id) {
        return inscricaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Inscrição não encontrada."));
    }
}