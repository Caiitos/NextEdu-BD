package com.example.nextedubd.dtos.users;

import jakarta.validation.constraints.*;

public record AlunoAtualizacaoDTO(@NotBlank @Size(max = 45) String nome,
                                  @NotBlank @Email @Size(max = 150) String email) {
}
