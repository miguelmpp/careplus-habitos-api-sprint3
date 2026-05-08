package br.com.fiap.careplus.habitos.beneficiario.domain;

import br.com.fiap.careplus.habitos.shared.vo.Endereco;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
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
@Table(name = "beneficiarios")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;

    @Column(nullable = false, length = 20)
    private String telefone;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "logradouro", column = @Column(name = "logradouro", nullable = false, length = 120)),
            @AttributeOverride(name = "numero", column = @Column(name = "numero", length = 20)),
            @AttributeOverride(name = "complemento", column = @Column(name = "complemento", length = 120)),
            @AttributeOverride(name = "bairro", column = @Column(name = "bairro", nullable = false, length = 80)),
            @AttributeOverride(name = "cidade", column = @Column(name = "cidade", nullable = false, length = 80)),
            @AttributeOverride(name = "uf", column = @Column(name = "uf", nullable = false, length = 2)),
            @AttributeOverride(name = "cep", column = @Column(name = "cep", nullable = false, length = 8))
    })
    private Endereco endereco;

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

    public void atualizarInformacoes(String nome, String email, String telefone, Endereco endereco) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.updatedAt = LocalDateTime.now();
    }

    public void inativar() {
        this.ativo = false;
        this.updatedAt = LocalDateTime.now();
    }
}