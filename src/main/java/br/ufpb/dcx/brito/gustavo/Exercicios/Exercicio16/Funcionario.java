package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio16;

import java.util.Objects;

public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String dataNasc;

    public Funcionario (String nome, String cpf, String dataNasc){
        this. nome = nome;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
    }

    public String getNome(){
        return this.nome;
    }
    public String getCpf(){
        return this.cpf;
    }
    public String getDataNasc(){
        return this.dataNasc;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setCpf (String cpf){
        this.cpf = cpf;
    }
    public void setDataNasc(String dataNasc){
        this.dataNasc = dataNasc;
    }

    public String toString(){
        return "FUNCIONARIO: " + nome + " CPF: "+ cpf + " NASCIMENTO: " + dataNasc;
    }

    public abstract double calcularSalario();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(cpf, that.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
}
