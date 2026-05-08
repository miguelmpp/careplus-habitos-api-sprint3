package br.com.fiap.careplus.habitos.beneficiario.repository;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

    Page<Beneficiario> findAllByAtivoTrue(Pageable pageable);
}