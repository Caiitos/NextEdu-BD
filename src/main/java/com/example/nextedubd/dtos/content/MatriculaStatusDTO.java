package com.example.nextedubd.dtos.content;

import com.example.nextedubd.enums.StatusMatricula;
import jakarta.validation.constraints.NotNull;

public record MatriculaStatusDTO(@NotNull StatusMatricula status) {
}
