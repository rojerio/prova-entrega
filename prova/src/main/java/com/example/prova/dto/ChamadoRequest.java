package com.example.prova.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ChamadoRequest<local>(

        @NotBlank(message = "O titulo do Chamado é obrigatório") String titulo,

        @NotBlank(message = "A Descrição é obrigatório") String descricao,

        @NotBlank(message = "O local é obrigatório") String local,

        @NotNull(message = "A data e hora são obrigatórias")
        LocalDateTime dataHoraInicio
) {
}
