package com.example.nextedubd.dtos.users;

import jakarta.validation.constraints.*;

public record ProfessorAtualizacaoDTO(@NotBlank @Size(max = 45) String nome,
                                      @NotBlank @Email @Size(max = 150) String email,
                                      @NotBlank @Size(max = 255) String especialidade,
                                      @Size(max = 255) String descricao) {
}
