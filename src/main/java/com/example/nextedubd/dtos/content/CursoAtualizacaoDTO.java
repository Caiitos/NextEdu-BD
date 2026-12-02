package com.example.nextedubd.dtos.content;

import com.example.nextedubd.enums.NivelCurso;
import jakarta.validation.constraints.*;

public record CursoAtualizacaoDTO(@NotBlank @Size(max = 45) String titulo, @NotBlank @Size(max = 255) String descricao,
                                  @Positive int cargaHoraria, @NotNull NivelCurso nivel, @NotNull Long idProfessor) {
}
