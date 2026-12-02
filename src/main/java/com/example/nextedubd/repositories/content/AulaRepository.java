package com.example.nextedubd.repositories.content;

import com.example.nextedubd.entities.content.Aula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AulaRepository extends JpaRepository<Aula, Long> {
    List<Aula> findByModulo_IdModuloOrderByOrdemAsc(Long idModulo);

    boolean existsByModulo_IdModulo(Long idModulo);

    boolean existsByModulo_IdModuloAndOrdem(Long idModulo, int ordem);

    boolean existsByModulo_IdModuloAndOrdemAndIdAulaNot(Long idModulo, int ordem, Long idAula);
}
