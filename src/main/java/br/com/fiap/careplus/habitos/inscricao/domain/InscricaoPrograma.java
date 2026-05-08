package br.com.fiap.careplus.habitos.inscricao.domain;

import br.com.fiap.careplus.habitos.beneficiario.domain.Beneficiario;
import br.com.fiap.careplus.habitos.programa.domain.ProgramaBemEstar;
import br.com.fiap.careplus.habitos.shared.enums.StatusInscricao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "inscricoes_programa")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InscricaoPrograma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "beneficiario_id", nullable = false)
    private Beneficiario beneficiario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "programa_id", nullable = false)
    private ProgramaBemEstar programa;

    @Column(name = "data_inscricao", nullable = false)
    private LocalDateTime dataInscricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusInscricao status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        var agora = LocalDateTime.now();

        if (this.dataInscricao == null) {
            this.dataInscricao = agora;
        }

        if (this.status == null) {
            this.status = StatusInscricao.ATIVA;
        }

        if (this.createdAt == null) {
            this.createdAt = agora;
        }

        if (this.updatedAt == null) {
            this.updatedAt = agora;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void cancelar() {
        this.status = StatusInscricao.CANCELADA;
        this.updatedAt = LocalDateTime.now();
    }
}