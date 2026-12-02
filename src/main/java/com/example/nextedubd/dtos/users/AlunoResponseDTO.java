package com.example.nextedubd.dtos.users;

import java.time.LocalDate;

public record AlunoResponseDTO(Long id, String nome, String email, LocalDate dataCadastro, boolean ativo) {
}
