package br.com.aeroporto.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Voo {
    private int id;
    private Aeroporto origem;
    private Aeroporto destino;
    private LocalDateTime data;
    private Duration duracao;
    private CompanhiaAerea companhia;
    private int capacidade;
    private String estado; // programado, embarque, decolado, atrasado, cancelado
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public Voo() {
    }

    public Voo(Aeroporto origem, Aeroporto destino, LocalDateTime data, Duration duracao, CompanhiaAerea companhia, int capacidade, String estado) {
        this.origem = origem;
        this.destino = destino;
        this.data = data;
        this.duracao = duracao;
        this.companhia = companhia;
        this.capacidade = capacidade;
        this.estado = estado;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Aeroporto getOrigem() {
        return origem;
    }

    public void setOrigem(Aeroporto origem) {
        this.origem = origem;
    }

    public Aeroporto getDestino() {
        return destino;
    }

    public void setDestino(Aeroporto destino) {
        this.destino = destino;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public Duration getDuracao() {
        return duracao;
    }

    public void setDuracao(Duration duracao) {
        this.duracao = duracao;
    }

    public CompanhiaAerea getCompanhia() {
        return companhia;
    }

    public void setCompanhia(CompanhiaAerea companhia) {
        this.companhia = companhia;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataModificacao() {
        return dataModificacao;
    }

    public void setDataModificacao(LocalDateTime dataModificacao) {
        this.dataModificacao = dataModificacao;
    }

    

    @Override
    public String toString() {
        return "Voo #" + id + ": " + origem.getAbreviacao() + " -> " + destino.getAbreviacao() + " em " + data + " ("
                + companhia.getAbreviacao() + ")";
    }
}
