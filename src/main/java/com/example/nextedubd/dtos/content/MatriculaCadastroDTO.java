package com.example.nextedubd.dtos.content;

import jakarta.validation.constraints.NotNull;

public record MatriculaCadastroDTO(@NotNull Long idAluno, @NotNull Long idCurso) {
}
