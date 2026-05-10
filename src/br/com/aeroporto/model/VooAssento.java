package br.com.aeroporto.model;

import java.time.LocalDateTime;

public class VooAssento {
    private int id;
    private Voo voo;
    private String codigoAssento;
    private Passageiro passageiro;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public VooAssento() {
    }

    public VooAssento(Voo voo, String codigoAssento, Passageiro passageiro) {
        this.voo = voo;
        this.codigoAssento = codigoAssento;
        this.passageiro = passageiro;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Voo getVoo() {
        return voo;
    }

    public void setVoo(Voo voo) {
        this.voo = voo;
    }

    public String getCodigoAssento() {
        return codigoAssento;
    }

    public void setCodigoAssento(String codigoAssento) {
        this.codigoAssento = codigoAssento;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public void setPassageiro(Passageiro passageiro) {
        this.passageiro = passageiro;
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
        return "Assento " + codigoAssento + " - Voo #" + (voo != null ? voo.getId() : "?") +
                " - Passageiro: " + (passageiro != null ? passageiro.getNome() : "-");
    }
}
