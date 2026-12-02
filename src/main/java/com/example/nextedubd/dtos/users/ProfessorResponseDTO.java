package com.example.nextedubd.dtos.users;

import java.time.LocalDate;

public record ProfessorResponseDTO(Long id, String nome, String email, String especialidade, String descricao,
                                   LocalDate dataCadastro, boolean ativo) {
}
