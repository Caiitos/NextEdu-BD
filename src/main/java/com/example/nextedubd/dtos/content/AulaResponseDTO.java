package com.example.nextedubd.dtos.content;

public record AulaResponseDTO(Long id, String titulo, String conteudo, int duracao, String descricao, String urlVideo,
                              int ordem, Long idModulo) {
}
