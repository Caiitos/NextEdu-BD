package com.example.nextedubd.controllers.user;

import com.example.nextedubd.dtos.users.*;
import com.example.nextedubd.services.users.ProfessorServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professores")
public class ProfessorController {
    private final ProfessorServices service;

    public ProfessorController(ProfessorServices service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfessorResponseDTO cadastrar(@Valid @RequestBody ProfessorCadastroDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping
    public List<ProfessorResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ProfessorResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public ProfessorResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody ProfessorAtualizacaoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desativar(@PathVariable Long id) {
        service.desativar(id);
    }
}
