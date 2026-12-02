package com.example.nextedubd.controllers.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.services.content.AulaServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aulas")
public class AulaController {
    private final AulaServices service;

    public AulaController(AulaServices service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AulaResponseDTO cadastrar(@Valid @RequestBody AulaCadastroDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping("/modulo/{idModulo}")
    public List<AulaResponseDTO> listarPorModulo(@PathVariable Long idModulo) {
        return service.listarPorModulo(idModulo);
    }

    @GetMapping("/{id}")
    public AulaResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public AulaResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody AulaAtualizacaoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
