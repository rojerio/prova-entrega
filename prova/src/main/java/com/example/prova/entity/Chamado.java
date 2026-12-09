package com.example.prova.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chamados")
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String titulo;
   private String descricao;
   private String local;

    @Enumerated(EnumType.STRING)
    private PrioridadeChamado prioridadeChamado;

    @Enumerated(EnumType.STRING)
    private StatusChamado statusChamado;

    private LocalDateTime dataHoraAbertura;

    @ManyToOne
    @JoinColumn(name = "chamado_id")
    private Chamado chamdo;

    public Chamado getChamdo() {
        return chamdo;
    }

    public void setChamdo(Chamado chamdo) {
        this.chamdo = chamdo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public PrioridadeChamado getPrioridadeChamado() {
        return prioridadeChamado;
    }

    public void setPrioridadeChamado(PrioridadeChamado prioridadeChamado) {
        this.prioridadeChamado = prioridadeChamado;
    }

    public StatusChamado getStatusChamado() {
        return statusChamado;
    }

    public void setStatusChamado(StatusChamado statusChamado) {
        this.statusChamado = statusChamado;
    }

    public LocalDateTime getDataHoraAbertura() {
        return dataHoraAbertura;
    }

    public void setDataHoraAbertura(LocalDateTime dataHoraAbertura) {
        this.dataHoraAbertura = dataHoraAbertura;
    }
}
