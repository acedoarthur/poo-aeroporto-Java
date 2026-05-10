package br.com.aeroporto.model;

import java.time.LocalDateTime;

public class DespachoBagagem{
    private int id;
    private Ticket ticket;
    private String documento;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public DespachoBagagem() {
    }

    public DespachoBagagem(Ticket ticket, String documento) {
        this.ticket = ticket;
        this.documento = documento;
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

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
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
