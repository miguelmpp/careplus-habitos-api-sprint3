package br.com.fiap.careplus.habitos.checkin.domain;

import br.com.fiap.careplus.habitos.inscricao.domain.InscricaoPrograma;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "checkins_diarios")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckInDiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inscricao_id", nullable = false)
    private InscricaoPrograma inscricao;

    @Column(name = "data_checkin", nullable = false)
    private LocalDate dataCheckIn;

    @Column(name = "quantidade_realizada", nullable = false)
    private Integer quantidadeRealizada;

    @Column(length = 255)
    private String observacao;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}