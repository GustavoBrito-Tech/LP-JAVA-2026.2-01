package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio11;

import java.util.Objects;

public class AtrativoTuristico {
    private String nome;
    private String cidade;
    private String estado;

    public AtrativoTuristico(String nome, String cidade, String estado){
        this.nome = nome;
        this.cidade = cidade;
        this.estado = estado;
    }
    public AtrativoTuristico() {
    }

    public String getNome(){
        return this.nome;
    }
    public String getCidade(){
        return this.cidade;
    }
    public String getEstado(){
        return this.estado;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setCidade(String cidade){
        this.cidade = cidade;
    }
    public void setEstado(String estado){
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AtrativoTuristico that = (AtrativoTuristico) o;
        return Objects.equals(nome, that.nome) && Objects.equals(cidade, that.cidade) && Objects.equals(estado, that.estado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cidade, estado);
    }
}
