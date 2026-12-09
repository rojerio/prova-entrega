package com.example.prova.service;

import com.example.prova.controller.ChamadoController;
import com.example.prova.dto.ChamadoRequest;

import jakarta.validation.Valid;

import java.util.List;

public class ChamadoService {

    public <ChamadoResponse> ChamadoResponse criar(@Valid ChamadoRequest dados) {
        return null;
    }

    public ChamadoController buscarPorId(Long id) {
        return null;
    }

    public <ChamadoResponse> ChamadoResponse atualizar(Long id, @Valid ChamadoRequest dados) {
        return null;
    }

}
