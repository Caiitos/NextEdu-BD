package com.example.nextedubd.services.content;

import com.example.nextedubd.dtos.content.*;
import com.example.nextedubd.entities.content.*;
import com.example.nextedubd.entities.users.Aluno;
import com.example.nextedubd.enums.*;
import com.example.nextedubd.exceptions.*;
import com.example.nextedubd.repositories.content.*;
import com.example.nextedubd.repositories.users.AlunoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatriculaServices {
    private final MatriculaRepository repository;
    private final AlunoRepository alunos;
    private final CursoRepository cursos;

    public MatriculaServices(MatriculaRepository repository, AlunoRepository alunos, CursoRepository cursos) {
        this.repository = repository;
        this.alunos = alunos;
        this.cursos = cursos;
    }

    @Transactional
    public MatriculaResponseDTO cadastrar(MatriculaCadastroDTO dto) {
        Aluno a = alunos.findById(dto.idAluno()).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado: " + dto.idAluno()));
        Curso c = cursos.findById(dto.idCurso()).orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + dto.idCurso()));

        if (!a.isAtivo()) throw new BusinessException("Aluno desativado não pode realizar matrícula.");

        if (c.getStatus() != StatusCurso.PUBLICADO)
            throw new BusinessException("Só é possível matricular em cursos publicados.");

        if (!c.getProfessor().isAtivo())
            throw new BusinessException("Não é possível matricular em curso de professor desativado.");

        if (repository.existsByAluno_IdUsuarioAndCurso_IdCurso(dto.idAluno(), dto.idCurso()))
            throw new BusinessException("Este aluno já possui matrícula neste curso.");

        Matricula m = new Matricula();
        m.setAluno(a);
        m.setCurso(c);
        m.setStatusMatricula(StatusMatricula.ATIVA);
        return resposta(repository.save(m));
    }

    @Transactional(readOnly = true)
    public MatriculaResponseDTO buscar(Long id) {
        return resposta(obter(id));
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarPorAluno(Long id) {
        if (!alunos.existsById(id)) throw new ResourceNotFoundException("Aluno não encontrado: " + id);
        return repository.findByAluno_IdUsuarioOrderByDataMatriculaDesc(id).stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarPorCurso(Long id) {
        if (!cursos.existsById(id)) throw new ResourceNotFoundException("Curso não encontrado: " + id);
        return repository.findByCurso_IdCursoOrderByDataMatriculaDesc(id).stream().map(this::resposta).toList();
    }

    @Transactional
    public MatriculaResponseDTO alterarStatus(Long id, MatriculaStatusDTO dto) {
        Matricula m = obter(id);
        if (m.getStatusMatricula() == StatusMatricula.CANCELADA && dto.status() == StatusMatricula.ATIVA)
            throw new BusinessException("Matrícula cancelada não pode ser reativada nesta versão.");
        m.setStatusMatricula(dto.status());
        return resposta(repository.save(m));
    }

    private Matricula obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada: " + id));
    }

    private MatriculaResponseDTO resposta(Matricula m) {
        return new MatriculaResponseDTO(m.getIdMatricula(), m.getDataMatricula(), m.getStatusMatricula(), m.getAluno().getIdUsuario(), m.getAluno().getNomeUsuario(), m.getCurso().getIdCurso(), m.getCurso().getTituloCurso());
    }
}
