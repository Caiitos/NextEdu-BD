package com.example.nextedubd.services.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.entities.content.*;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.content.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ModuloServices {
    private final ModuloRepository repository;
    private final CursoRepository cursos;
    private final AulaRepository aulas;

    public ModuloServices(ModuloRepository repository, CursoRepository cursos, AulaRepository aulas) {
        this.repository = repository;
        this.cursos = cursos;
        this.aulas = aulas;
    }

    @Transactional
    public ModuloResponseDTO cadastrar(ModuloCadastroDTO dto) {
        Curso c = curso(dto.idCurso());
        if (repository.existsByCurso_IdCursoAndOrdem(dto.idCurso(), dto.ordem()))
            throw new BusinessException("Já existe um módulo com essa ordem neste curso.");
        Modulo m = new Modulo();
        preencher(m, dto.titulo(), dto.descricao(), dto.ordem(), c);
        return resposta(repository.save(m));
    }

    @Transactional(readOnly = true)
    public List<ModuloResponseDTO> listarPorCurso(Long id) {
        curso(id);
        return repository.findByCurso_IdCursoOrderByOrdemAsc(id).stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public ModuloResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional
    public ModuloResponseDTO atualizar(Long id, ModuloAtualizacaoDTO dto) {
        Modulo m = obter(id);
        Curso c = curso(dto.idCurso());
        if (repository.existsByCurso_IdCursoAndOrdemAndIdModuloNot(dto.idCurso(), dto.ordem(), id))
            throw new BusinessException("Já existe um módulo com essa ordem neste curso.");
        preencher(m, dto.titulo(), dto.descricao(), dto.ordem(), c);
        return resposta(repository.save(m));
    }

    @Transactional
    public void excluir(Long id) {
        obter(id);
        if (aulas.existsByModulo_IdModulo(id))
            throw new BusinessException("Remova as aulas antes de excluir este módulo.");
        repository.deleteById(id);
    }

    private void preencher(Modulo m, String t, String d, int o, Curso c) {
        m.setTitulo(t.trim());
        m.setDescricao(d);
        m.setOrdem(o);
        m.setCurso(c);
    }

    private Modulo obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Módulo não encontrado: " + id));
    }

    private Curso curso(Long id) {
        return cursos.findById(id).orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + id));
    }

    private ModuloResponseDTO resposta(Modulo m) {
        return new ModuloResponseDTO(m.getIdModulo(), m.getTitulo(), m.getDescricao(), m.getOrdem(), m.getCurso().getIdCurso(), m.getCurso().getTituloCurso());
    }
}
