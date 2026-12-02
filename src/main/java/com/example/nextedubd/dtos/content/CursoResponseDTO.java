package com.example.nextedubd.dtos.content;

import com.example.nextedubd.enums.*;

public record CursoResponseDTO(Long id, String titulo, String descricao, int cargaHoraria, NivelCurso nivel,
                               StatusCurso status, Long idProfessor, String nomeProfessor) {
}
