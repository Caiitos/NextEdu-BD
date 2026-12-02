package com.example.nextedubd.services.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.entities.content.Curso;
import com.example.nextedubd.entities.users.Professor;
import com.example.nextedubd.enums.StatusCurso;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.content.CursoRepository;
import com.example.nextedubd.repositories.users.ProfessorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServices {
    private final CursoRepository repository;
    private final ProfessorRepository professores;

    public CursoServices(CursoRepository repository, ProfessorRepository professores) {
        this.repository = repository;
        this.professores = professores;
    }

    @Transactional
    public CursoResponseDTO cadastrar(CursoCadastroDTO dto) {
        Professor p = professor(dto.idProfessor());
        if (!p.isAtivo()) throw new BusinessException("Professor desativado não pode receber novos cursos.");
        Curso c = new Curso();
        preencher(c, dto.titulo(), dto.descricao(), dto.cargaHoraria(), dto.nivel(), p);
        c.setStatus(StatusCurso.RASCUNHO);
        return resposta(repository.save(c));
    }

    @Transactional(readOnly = true)
    public List<CursoResponseDTO> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public CursoResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional(readOnly = true)
    public List<CursoResponseDTO> listarPorProfessor(Long id) {
        professor(id);
        return repository.findByProfessor_IdUsuarioOrderByIdCursoDesc(id).stream().map(this::resposta).toList();
    }

    @Transactional
    public CursoResponseDTO atualizar(Long id, CursoAtualizacaoDTO dto) {
        Curso c = obter(id);
        Professor p = professor(dto.idProfessor());
        if (!p.isAtivo()) throw new BusinessException("Professor desativado não pode ser associado a um curso.");
        preencher(c, dto.titulo(), dto.descricao(), dto.cargaHoraria(), dto.nivel(), p);
        return resposta(repository.save(c));
    }

    @Transactional
    public CursoResponseDTO alterarStatus(Long id, CursoStatusDTO dto) {
        Curso c = obter(id);
        if (dto.status() == StatusCurso.PUBLICADO && !c.getProfessor().isAtivo())
            throw new BusinessException("Não é possível publicar curso de professor desativado.");
        c.setStatus(dto.status());
        return resposta(repository.save(c));
    }

    private void preencher(Curso c, String titulo, String descricao, int carga, com.example.nextedubd.enums.NivelCurso nivel, Professor p) {
        c.setTituloCurso(titulo.trim());
        c.setDescricaoCurso(descricao.trim());
        c.setCargaHoraria(carga);
        c.setNivel(nivel);
        c.setProfessor(p);
    }

    private Curso obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + id));
    }

    private Professor professor(Long id) {
        return professores.findById(id).orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado: " + id));
    }

    private CursoResponseDTO resposta(Curso c) {
        return new CursoResponseDTO(c.getIdCurso(), c.getTituloCurso(), c.getDescricaoCurso(), c.getCargaHoraria(), c.getNivel(), c.getStatus(), c.getProfessor().getIdUsuario(), c.getProfessor().getNomeUsuario());
    }
}
