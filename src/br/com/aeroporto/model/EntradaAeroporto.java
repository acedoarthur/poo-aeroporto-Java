package br.com.aeroporto.model;

import java.time.LocalDateTime;

public class EntradaAeroporto {
    private int id;
    private Ticket ticket;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public EntradaAeroporto() {
    }

    public EntradaAeroporto(Ticket ticket) {
        this.ticket = ticket;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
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

   
}
