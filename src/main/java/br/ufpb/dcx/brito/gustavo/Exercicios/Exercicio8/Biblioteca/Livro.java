package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio8.Biblioteca;

public class Livro {
    private String genero;
    private int classIndicativa;
    private String nome;
    private String autor;
    private String sinopse;
    private String editora;
    private boolean disponivel;

    public Livro(String genero, int classIndicativa, String nome, String autor, String sinopse, String editora, boolean disponivel){
        this.genero = genero;
        this.classIndicativa = classIndicativa;
        this.nome = nome;
        this.autor = autor;
        this.sinopse = sinopse;
        this.editora = editora;
        this.disponivel = disponivel;
    }

    public void setGenero( String genero){
        this.genero = genero;
    }
    public void setClassIndicativa( int classIndicatica){
        this.classIndicativa = classIndicativa;
    }
    public void setNome (String nome){
        this.nome = nome;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }
    public void setSinopse(String sinopse){
        this.sinopse = sinopse;
    }
    public void setEditora(String Editora){
        this.editora = editora ;
    }
    public void setDisponivel( boolean disponivel){
        this.disponivel = disponivel;
    }

    public int getClassIndicativa() {
        return classIndicativa;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public String getGenero() {
        return genero;
    }

    public String getNome() {
        return nome;
    }

    public String getSinopse() {
        return sinopse;
    }
    public boolean getDisponivel(){
        return disponivel;
    }

    public String toString() {
        return "Livro {" +
                "\n  Nome: " + nome +
                "\n  Autor: " + autor +
                "\n  Gênero: " + genero +
                "\n  Classificação indicativa: " + classIndicativa +
                "\n  Editora: " + editora +
                "\n  Sinopse: " + sinopse +
                "\n  Disponível: " + (disponivel ? "Sim" : "Não") +
                "\n}";
    }


}

