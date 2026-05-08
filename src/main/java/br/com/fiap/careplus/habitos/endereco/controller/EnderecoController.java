package br.com.fiap.careplus.habitos.endereco.controller;

import br.com.fiap.careplus.habitos.endereco.dto.DadosEnderecoCep;
import br.com.fiap.careplus.habitos.endereco.service.EnderecoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enderecos")
@RequiredArgsConstructor
public class EnderecoController {

    private final EnderecoService service;

    @GetMapping("/{cep}")
    public ResponseEntity<DadosEnderecoCep> buscarPorCep(@PathVariable String cep) {
        return ResponseEntity.ok(service.buscarPorCep(cep));
    }
}