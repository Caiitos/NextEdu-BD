package com.example.nextedubd.controllers.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.services.content.ModuloServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modulos")
public class ModuloController {
    private final ModuloServices service;

    public ModuloController(ModuloServices service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ModuloResponseDTO cadastrar(@Valid @RequestBody ModuloCadastroDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping("/curso/{idCurso}")
    public List<ModuloResponseDTO> listarPorCurso(@PathVariable Long idCurso) {
        return service.listarPorCurso(idCurso);
    }

    @GetMapping("/{id}")
    public ModuloResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public ModuloResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody ModuloAtualizacaoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
