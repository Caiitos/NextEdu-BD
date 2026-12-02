package com.example.nextedubd.repositories.content;

import com.example.nextedubd.entities.content.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuloRepository extends JpaRepository<Modulo, Long> {
    List<Modulo> findByCurso_IdCursoOrderByOrdemAsc(Long idCurso);

    boolean existsByCurso_IdCursoAndOrdem(Long idCurso, int ordem);

    boolean existsByCurso_IdCursoAndOrdemAndIdModuloNot(Long idCurso, int ordem, Long idModulo);
}
