package br.com.fiap.careplus.habitos.shared.dto;

import br.com.fiap.careplus.habitos.shared.vo.Endereco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosEndereco(

        @NotBlank(message = "Logradouro é obrigatório")
        @Size(max = 120, message = "Logradouro deve ter no máximo 120 caracteres")
        String logradouro,

        @Size(max = 20, message = "Número deve ter no máximo 20 caracteres")
        String numero,

        @Size(max = 120, message = "Complemento deve ter no máximo 120 caracteres")
        String complemento,

        @NotBlank(message = "Bairro é obrigatório")
        @Size(max = 80, message = "Bairro deve ter no máximo 80 caracteres")
        String bairro,

        @NotBlank(message = "Cidade é obrigatória")
        @Size(max = 80, message = "Cidade deve ter no máximo 80 caracteres")
        String cidade,

        @NotBlank(message = "UF é obrigatória")
        @Pattern(regexp = "^[A-Z]{2}$", message = "UF deve conter 2 letras maiúsculas")
        String uf,

        @NotBlank(message = "CEP é obrigatório")
        @Pattern(regexp = "^\\d{8}$", message = "CEP deve conter exatamente 8 números")
        String cep

) {
    public Endereco paraVo() {
        return new Endereco(logradouro, numero, complemento, bairro, cidade, uf, cep);
    }

    public static DadosEndereco deVo(Endereco endereco) {
        return new DadosEndereco(
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getUf(),
                endereco.getCep()
        );
    }
}