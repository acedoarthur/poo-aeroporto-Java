package br.com.aeroporto.model;
import java.time.LocalDateTime;

public class BoardingPass {
    private int id;
    private Ticket ticket;
    private String codigo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public BoardingPass() {
    }

    public BoardingPass(Ticket ticket, String codigo) {
        this.ticket = ticket;
        this.codigo = codigo;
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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
        return "BoardingPass #" + id + " [" + codigo + "] - Ticket " + (ticket != null ? ticket.getCodigo() : "?");
    }
}
