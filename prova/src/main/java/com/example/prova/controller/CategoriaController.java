package com.example.prova.controller;


import com.example.prova.dto.CategoriaRequest;
import com.example.prova.entity.Categoria;
import com.example.prova.entity.PrioridadeChamado;
import com.example.prova.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service){
        this.service = service;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public <CategoriaResponse> CategoriaResponse criar(@RequestBody @Valid CategoriaRequest dados) {
        return service.criar(dados);
    }

    @GetMapping
    public List<CategoriaController> listar(@RequestParam(required = false) Long categoriaID,
                                            @RequestParam(required = false) PrioridadeChamado status) {
        return service.listar(categoriaID, status);
    }

    @GetMapping("/{id}")
    public CategoriaController buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public <CategoriaResponse> CategoriaResponse atualizar(@PathVariable Long id,
                                                           @RequestBody @Valid CategoriaRequest dados) {
        return service.atualizar(id, dados);
    }

}
