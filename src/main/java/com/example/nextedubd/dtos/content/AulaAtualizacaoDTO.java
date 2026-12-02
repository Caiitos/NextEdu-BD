package com.example.nextedubd.dtos.content;

import jakarta.validation.constraints.*;

public record AulaAtualizacaoDTO(@NotBlank @Size(max = 45) String titulo, @NotBlank @Size(max = 255) String conteudo,
                                 @Positive int duracao, @Size(max = 255) String descricao,
                                 @Size(max = 255) String urlVideo, @Positive int ordem, @NotNull Long idModulo) {
}
