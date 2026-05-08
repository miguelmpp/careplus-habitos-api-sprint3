package br.com.fiap.careplus.habitos.inscricao.controller;

import br.com.fiap.careplus.habitos.inscricao.dto.*;
import br.com.fiap.careplus.habitos.inscricao.service.InscricaoProgramaService;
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
@RequestMapping("/inscricoes")
@RequiredArgsConstructor
public class InscricaoProgramaController {

    private final InscricaoProgramaService service;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoInscricao> cadastrar(
            @RequestBody @Valid DadosCadastroInscricao dados,
            UriComponentsBuilder uriBuilder
    ) {
        DadosDetalhamentoInscricao response = service.cadastrar(dados);
        URI uri = uriBuilder.path("/inscricoes/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemInscricao>> listar(
            @PageableDefault(size = 10, sort = {"dataInscricao"}) Pageable pageable
    ) {
        return ResponseEntity.ok(service.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoInscricao> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<DadosDetalhamentoInscricao> cancelar(
            @PathVariable Long id,
            @RequestBody @Valid DadosCancelamentoInscricao dados
    ) {
        return ResponseEntity.ok(service.cancelar(id, dados));
    }

    @GetMapping("/{id}/progresso")
    public ResponseEntity<DadosProgressoInscricao> progresso(@PathVariable Long id) {
        return ResponseEntity.ok(service.consultarProgresso(id));
    }
}