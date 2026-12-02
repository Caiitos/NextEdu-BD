package com.example.nextedubd.dtos.users;

import jakarta.validation.constraints.*;

public record ProfessorCadastroDTO(@NotBlank @Size(max = 45) String nome,
                                   @NotBlank @Email @Size(max = 150) String email,
                                   @NotBlank @Size(min = 8, max = 72) String senha,
                                   @NotBlank @Size(max = 255) String especialidade, @Size(max = 255) String descricao) {
}
