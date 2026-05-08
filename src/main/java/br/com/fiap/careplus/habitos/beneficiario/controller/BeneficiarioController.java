package br.com.fiap.careplus.habitos.beneficiario.controller;

import br.com.fiap.careplus.habitos.beneficiario.dto.DadosAtualizacaoBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosCadastroBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosDetalhamentoBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.dto.DadosListagemBeneficiario;
import br.com.fiap.careplus.habitos.beneficiario.service.BeneficiarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/beneficiarios")
@RequiredArgsConstructor
public class BeneficiarioController {

    private final BeneficiarioService service;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoBeneficiario> cadastrar(
            @RequestBody @Valid DadosCadastroBeneficiario dados,
            UriComponentsBuilder uriBuilder
    ) {
        DadosDetalhamentoBeneficiario response = service.cadastrar(dados);
        URI uri = uriBuilder.path("/beneficiarios/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemBeneficiario>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable pageable
    ) {
        return ResponseEntity.ok(service.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoBeneficiario> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @PutMapping
    public ResponseEntity<DadosDetalhamentoBeneficiario> atualizar(
            @RequestBody @Valid DadosAtualizacaoBeneficiario dados
    ) {
        return ResponseEntity.ok(service.atualizar(dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        service.inativar(id);
        return ResponseEntity.noContent().build();
    }
}