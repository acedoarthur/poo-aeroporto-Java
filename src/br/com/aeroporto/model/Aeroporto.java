package br.com.aeroporto.model;
import java.time.LocalDateTime;

public class Aeroporto  {
    private int id;
    private String nome;
    private String abreviacao;
    private String cidade;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataModificacao;

    public Aeroporto() {
    }

    public Aeroporto(String nome, String abreviacao, String cidade) {
        this.nome = nome;
        this.abreviacao = abreviacao;
        this.cidade = cidade;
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

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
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
        return "id: " + id + ", nome: " + nome + ", abreviacao: " + abreviacao + ", cidade: " + cidade;
    }

    
}
