package br.com.fiap.careplus.habitos.programa.domain;

import br.com.fiap.careplus.habitos.shared.enums.CategoriaPrograma;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "programas_bem_estar")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgramaBemEstar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CategoriaPrograma categoria;

    @Column(name = "duracao_em_dias", nullable = false)
    private Integer duracaoEmDias;

    @Column(name = "meta_diaria", nullable = false)
    private Integer metaDiaria;

    @Column(nullable = false)
    private Boolean ativo;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        var agora = LocalDateTime.now();
        if (this.ativo == null) {
            this.ativo = true;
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

    public void atualizarInformacoes(
            String titulo,
            String descricao,
            CategoriaPrograma categoria,
            Integer duracaoEmDias,
            Integer metaDiaria
    ) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.duracaoEmDias = duracaoEmDias;
        this.metaDiaria = metaDiaria;
        this.updatedAt = LocalDateTime.now();
    }

    public void inativar() {
        this.ativo = false;
        this.updatedAt = LocalDateTime.now();
    }
}