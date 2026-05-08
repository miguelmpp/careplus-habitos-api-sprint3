package br.com.fiap.careplus.habitos.programa.controller;

import br.com.fiap.careplus.habitos.programa.dto.DadosAtualizacaoPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosCadastroPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosDetalhamentoPrograma;
import br.com.fiap.careplus.habitos.programa.dto.DadosListagemPrograma;
import br.com.fiap.careplus.habitos.programa.service.ProgramaBemEstarService;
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
@RequestMapping("/programas")
@RequiredArgsConstructor
public class ProgramaBemEstarController {

    private final ProgramaBemEstarService service;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoPrograma> cadastrar(
            @RequestBody @Valid DadosCadastroPrograma dados,
            UriComponentsBuilder uriBuilder
    ) {
        DadosDetalhamentoPrograma response = service.cadastrar(dados);
        URI uri = uriBuilder.path("/programas/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemPrograma>> listar(
            @PageableDefault(size = 10, sort = {"titulo"}) Pageable pageable
    ) {
        return ResponseEntity.ok(service.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoPrograma> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @PutMapping
    public ResponseEntity<DadosDetalhamentoPrograma> atualizar(
            @RequestBody @Valid DadosAtualizacaoPrograma dados
    ) {
        return ResponseEntity.ok(service.atualizar(dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        service.inativar(id);
        return ResponseEntity.noContent().build();
    }
}