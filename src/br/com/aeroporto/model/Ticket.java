package br.com.aeroporto.model;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private double valor;
    private Voo voo;
    private Passageiro passageiro;
    private String codigo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public Ticket() {
    }

    public Ticket(double valor, Voo voo, Passageiro passageiro, String codigo) {
        this.valor = valor;
        this.voo = voo;
        this.passageiro = passageiro;
        this.codigo = codigo;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Voo getVoo() {
        return voo;
    }

    public void setVoo(Voo voo) {
        this.voo = voo;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public void setPassageiro(Passageiro passageiro) {
        this.passageiro = passageiro;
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
        return "Ticket #" + id + " [" + codigo + "] - Voo " + (voo != null ? voo.getId() : "?") + " - R$" + valor;
    }
}
