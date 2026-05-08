package br.com.fiap.careplus.habitos.endereco.service;

import br.com.fiap.careplus.habitos.endereco.dto.DadosEnderecoCep;
import br.com.fiap.careplus.habitos.shared.exception.RegraDeNegocioException;
import br.com.fiap.careplus.habitos.shared.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final RestTemplateBuilder restTemplateBuilder;

    public DadosEnderecoCep buscarPorCep(String cep) {
        String cepNormalizado = cep.replaceAll("\\D", "");

        if (!cepNormalizado.matches("\\d{8}")) {
            throw new RegraDeNegocioException("CEP inválido. Informe exatamente 8 números.");
        }

        RestTemplate restTemplate = restTemplateBuilder.build();

        try {
            DadosEnderecoCep response = restTemplate.getForObject(
                    "https://viacep.com.br/ws/{cep}/json/",
                    DadosEnderecoCep.class,
                    cepNormalizado
            );

            if (response == null || Boolean.TRUE.equals(response.erro())) {
                throw new RecursoNaoEncontradoException("CEP não encontrado.");
            }

            return response;
        } catch (RestClientException ex) {
            throw new RegraDeNegocioException("Não foi possível consultar o serviço externo de CEP.");
        }
    }
}