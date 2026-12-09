package com.example.prova.dto;

import com.example.prova.entity.Categoria;

import static sun.security.pkcs11.wrapper.Functions.getId;

public record CaterogiaResponse(
        Long id,
        String nome,
        String descricao


) {

    public record CategoriaResumo( String nome, String descricao){

    }

    public record CategoriaResponse (Categoria){

        return new

        CategoriaResponse(
                CategoriaResumo() {

        }
        )
    }
}
