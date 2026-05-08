package br.com.fiap.careplus.habitos.checkin.repository;

import br.com.fiap.careplus.habitos.checkin.domain.CheckInDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CheckInDiarioRepository extends JpaRepository<CheckInDiario, Long> {

    @Query("""
            select case when count(c) > 0 then true else false end
            from CheckInDiario c
            where c.inscricao.id = :inscricaoId
              and c.dataCheckIn = :dataCheckIn
            """)
    boolean existsByInscricaoIdAndDataCheckIn(
            @Param("inscricaoId") Long inscricaoId,
            @Param("dataCheckIn") LocalDate dataCheckIn
    );

    @Query("""
            select count(c)
            from CheckInDiario c
            where c.inscricao.id = :inscricaoId
            """)
    long countByInscricaoId(@Param("inscricaoId") Long inscricaoId);

    @Query("""
            select c
            from CheckInDiario c
            where c.inscricao.id = :inscricaoId
            order by c.dataCheckIn asc
            """)
    List<CheckInDiario> findAllByInscricaoIdOrderByDataCheckInAsc(
            @Param("inscricaoId") Long inscricaoId
    );
}