package br.com.fiap.careplus.habitos.inscricao.repository;

import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InscricaoProgramaRepository extends JpaRepository<InscricaoPrograma, Long> {

    boolean existsByBeneficiarioIdAndProgramaIdAndStatus(
            Long beneficiarioId,
            Long programaId,
            StatusInscricao status
    );

    @Override
    @EntityGraph(attributePaths = {"beneficiario", "programa"})
    Optional<InscricaoPrograma> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"beneficiario", "programa"})
    Page<InscricaoPrograma> findAll(Pageable pageable);
}