package com.example.nextedubd.repositories.content;

import com.example.nextedubd.entities.content.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByProfessor_IdUsuarioOrderByIdCursoDesc(Long idProfessor);
}
