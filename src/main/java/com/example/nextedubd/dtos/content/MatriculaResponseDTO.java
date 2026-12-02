package com.example.nextedubd.dtos.content;

import com.example.nextedubd.enums.StatusMatricula;

import java.time.LocalDate;

public record MatriculaResponseDTO(Long id, LocalDate dataMatricula, StatusMatricula status, Long idAluno,
                                   String nomeAluno, Long idCurso, String tituloCurso) {
}
