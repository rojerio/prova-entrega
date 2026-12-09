package com.example.prova.service;

import com.example.prova.controller.CategoriaController;
import com.example.prova.dto.CategoriaRequest;
import com.example.prova.entity.PrioridadeChamado;
import jakarta.validation.Valid;

import java.util.List;

public class CategoriaService {
    public <CategoriaResponse> CategoriaResponse criar(@Valid CategoriaRequest dados) {
        return null;
    }

    public List<CategoriaController> listar(Long categoriaID, PrioridadeChamado status) {
        return null;
    }

    public CategoriaController buscarPorId(Long id) {
        return null;
    }

    public <CategoriaResponse> CategoriaResponse atualizar(Long id, @Valid CategoriaRequest dados) {
        return null;
    }
}
