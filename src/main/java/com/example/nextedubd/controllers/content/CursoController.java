package com.example.nextedubd.controllers.content;

import com.example.nextedubd.dtos.content.CursoAtualizacaoDTO;
import com.example.nextedubd.dtos.content.CursoCadastroDTO;
import com.example.nextedubd.dtos.content.CursoResponseDTO;
import com.example.nextedubd.dtos.content.CursoStatusDTO;
import com.example.nextedubd.services.content.CursoServices;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoServices service;

    public CursoController(CursoServices service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoResponseDTO cadastrar(
            @Valid @RequestBody CursoCadastroDTO dto) {
        return service.cadastrar(dto);
    }


    @GetMapping
    public List<CursoResponseDTO> listar() {
        return service.listar();
    }


    @GetMapping("/{id}")
    public CursoResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }


    @GetMapping("/professor/{idProfessor}")
    public List<CursoResponseDTO> listarPorProfessor(
            @PathVariable Long idProfessor) {
        return service.listarPorProfessor(idProfessor);
    }


    @PutMapping("/{id}")
    public CursoResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CursoAtualizacaoDTO dto) {
        return service.atualizar(id, dto);
    }


    @PatchMapping("/{id}/status")
    public CursoResponseDTO alterarStatus(
            @PathVariable Long id,
            @Valid @RequestBody CursoStatusDTO dto) {
        return service.alterarStatus(id, dto);
    }
}