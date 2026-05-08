package br.com.fiap.careplus.habitos.programa.repository;

import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgramaBemEstarRepository extends JpaRepository<ProgramaBemEstar, Long> {

    Page<ProgramaBemEstar> findAllByAtivoTrue(Pageable pageable);
}