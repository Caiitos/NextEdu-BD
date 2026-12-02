package com.example.nextedubd.controllers.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.services.content.MatriculaServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {
    private final MatriculaServices service;

    public MatriculaController(MatriculaServices service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponseDTO cadastrar(@Valid @RequestBody MatriculaCadastroDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping("/{id}")
    public MatriculaResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @GetMapping("/aluno/{idAluno}")
    public List<MatriculaResponseDTO> listarPorAluno(@PathVariable Long idAluno) {
        return service.listarPorAluno(idAluno);
    }

    @GetMapping("/curso/{idCurso}")
    public List<MatriculaResponseDTO> listarPorCurso(@PathVariable Long idCurso) {
        return service.listarPorCurso(idCurso);
    }

    @PatchMapping("/{id}/status")
    public MatriculaResponseDTO alterarStatus(@PathVariable Long id, @Valid @RequestBody MatriculaStatusDTO dto) {
        return service.alterarStatus(id, dto);
    }
}
