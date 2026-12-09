package com.example.prova.controller;

import com.example.prova.dto.ChamadoRequest;
import com.example.prova.entity.PrioridadeChamado;
import com.example.prova.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Chamados")
public class ChamadoController {

    private final CategoriaService service;
    private Long ChamadoID;

    public ChamadoController(CategoriaService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public <ChamadoResponse> ChamadoResponse criar(@RequestBody @Valid ChamadoRequest dados) {
        return service.criar(dados);
    }

    @GetMapping
    public List<ChamadoController> listar(@RequestParam(required = false) Long chamadoID,
                                            @RequestParam(required = false) PrioridadeChamado status) {
        return service.listar(ChamadoID, status);
    }

    @PutMapping("/{id}")
    public <ChamadoResponse> ChamadoResponse atualizar(@PathVariable Long id,
                                                           @RequestBody @Valid ChamadoRequest dados) {
        return service.atualizar(id, dados);
    }

}
