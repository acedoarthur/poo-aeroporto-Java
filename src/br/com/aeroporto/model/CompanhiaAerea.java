package br.com.aeroporto.model;

import java.time.LocalDateTime;

public class CompanhiaAerea {
    private int id;
    private String nome;
    private String abreviacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public CompanhiaAerea() {
    }

    public CompanhiaAerea(String nome, String abreviacao) {
        this.nome = nome;
        this.abreviacao = abreviacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAbreviacao() {
        return abreviacao;
    }

    public void setAbreviacao(String abreviacao) {
        this.abreviacao = abreviacao;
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
        return abreviacao + " - " + nome;
    }
}
