package br.com.fiap.careplus.habitos.checkin.controller;

import br.com.fiap.careplus.habitos.checkin.dto.DadosCadastroCheckIn;
import br.com.fiap.careplus.habitos.checkin.dto.DadosDetalhamentoCheckIn;
import br.com.fiap.careplus.habitos.checkin.dto.DadosListagemCheckIn;
import br.com.fiap.careplus.habitos.checkin.service.CheckInDiarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CheckInDiarioController {

    private final CheckInDiarioService service;

    @PostMapping("/checkins")
    public ResponseEntity<DadosDetalhamentoCheckIn> cadastrar(
            @RequestBody @Valid DadosCadastroCheckIn dados
    ) {
        return ResponseEntity.ok(service.cadastrar(dados));
    }

    @GetMapping("/inscricoes/{id}/checkins")
    public ResponseEntity<List<DadosListagemCheckIn>> listarPorInscricao(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarPorInscricao(id));
    }
}