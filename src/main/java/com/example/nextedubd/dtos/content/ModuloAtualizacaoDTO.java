package com.example.nextedubd.dtos.content;

import jakarta.validation.constraints.*;

public record ModuloAtualizacaoDTO(@NotBlank @Size(max = 45) String titulo, @Size(max = 255) String descricao,
                                   @Positive int ordem, @NotNull Long idCurso) {
}
