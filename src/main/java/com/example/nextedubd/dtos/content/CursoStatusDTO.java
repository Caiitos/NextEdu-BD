package com.example.nextedubd.dtos.content;

import com.example.nextedubd.enums.StatusCurso;
import jakarta.validation.constraints.NotNull;

public record CursoStatusDTO(@NotNull StatusCurso status) {
}
