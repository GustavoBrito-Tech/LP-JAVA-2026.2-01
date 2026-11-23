package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio15;

import java.util.List;
public class Atleta {
    private String codigo;
    private int idade;
    private List<Telefone> telefones;


    public Atleta(String codigo, int idade, List<Telefone> telefones) {
        this.codigo = codigo;
        this.idade = idade;
        this.telefones = telefones;
    } //… outros métodos da classe

    public String getCodigo() {
        return codigo;
    }
    public List<Telefone> getTelefones() {
        return telefones;
    }
    public int getIdade() {
        return idade;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public void cadastraTelefone (Telefone tel){
        this.telefones.add(tel);
    }
}