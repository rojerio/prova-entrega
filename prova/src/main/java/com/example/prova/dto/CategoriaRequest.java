package com.example.prova.dto;

import jakarta.validation.constraints.NotBlank;


public record CategoriaRequest(
        @NotBlank(message = "O nome da Categoria é obrigatório") String nome,

        @NotBlank(message = "A Descrição é obrigatório") String descricao
) { }
