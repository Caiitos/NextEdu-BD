package com.example.nextedubd.repositories.content;

import com.example.nextedubd.entities.content.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByAluno_IdUsuarioOrderByDataMatriculaDesc(Long idAluno);

    List<Matricula> findByCurso_IdCursoOrderByDataMatriculaDesc(Long idCurso);

    boolean existsByAluno_IdUsuarioAndCurso_IdCurso(Long idAluno, Long idCurso);
}
