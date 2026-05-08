package br.com.fiap.careplus.habitos.beneficiario.service;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosAtualizacaoBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosCadastroBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosDetalhamentoBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosListagemBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.repository.BeneficiarioRepository;
import br.com.fiap.careplus.habitos.shared.exception.RegraDeNegocioException;
import br.com.fiap.careplus.habitos.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BeneficiarioService {

    private final BeneficiarioRepository repository;

    @Transactional
    public DadosDetalhamentoBeneficiario cadastrar(DadosCadastroBeneficiario dados) {
        if (repository.existsByEmail(dados.email())) {
            throw new RegraDeNegocioException("Já existe beneficiário cadastrado com este e-mail.");
        }

        if (repository.existsByCpf(dados.cpf())) {
            throw new RegraDeNegocioException("Já existe beneficiário cadastrado com este CPF.");
        }

        Beneficiario beneficiario = Beneficiario.builder()
                .nome(dados.nome())
                .email(dados.email())
                .cpf(dados.cpf())
                .telefone(dados.telefone())
                .endereco(dados.endereco().paraVo())
                .ativo(true)
                .build();

        repository.save(beneficiario);

        return new DadosDetalhamentoBeneficiario(beneficiario);
    }

    public Page<DadosListagemBeneficiario> listar(Pageable pageable) {
        return repository.findAllByAtivoTrue(pageable).map(DadosListagemBeneficiario::new);
    }

    public DadosDetalhamentoBeneficiario detalhar(Long id) {
        Beneficiario beneficiario = buscarPorId(id);
        return new DadosDetalhamentoBeneficiario(beneficiario);
    }

    @Transactional
    public DadosDetalhamentoBeneficiario atualizar(DadosAtualizacaoBeneficiario dados) {
        Beneficiario beneficiario = buscarPorId(dados.id());

        if (!beneficiario.getAtivo()) {
            throw new RegraDeNegocioException("Beneficiário inativo não pode ser atualizado.");
        }

        if (!beneficiario.getEmail().equals(dados.email()) && repository.existsByEmail(dados.email())) {
            throw new RegraDeNegocioException("Já existe beneficiário cadastrado com este e-mail.");
        }

        beneficiario.atualizarInformacoes(
                dados.nome(),
                dados.email(),
                dados.telefone(),
                dados.endereco().paraVo()
        );

        return new DadosDetalhamentoBeneficiario(beneficiario);
    }

    @Transactional
    public void inativar(Long id) {
        Beneficiario beneficiario = buscarPorId(id);

        if (!beneficiario.getAtivo()) {
            throw new RegraDeNegocioException("Beneficiário já está inativo.");
        }

        beneficiario.inativar();
    }

    private Beneficiario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Beneficiário não encontrado."));
    }
}