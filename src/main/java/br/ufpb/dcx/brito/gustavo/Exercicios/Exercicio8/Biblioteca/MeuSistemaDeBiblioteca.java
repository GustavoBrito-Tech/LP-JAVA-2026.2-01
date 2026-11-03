package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio8.Biblioteca;
import java.util.ArrayList;

public class MeuSistemaDeBiblioteca implements SistemaBiblioteca{
    private ArrayList<Livro> acervo;


    public MeuSistemaDeBiblioteca(){
        this.acervo = new ArrayList<>();
    }

    @Override
    public void adicionarLivro(Livro livro){
        this.acervo.add(livro);
    }

    @Override
    public void removerLivro(String titulo){
        Livro livro = buscarLivroPorTitulo(titulo);

        if(livro != null){
            this.acervo.remove(livro);
        }
    }

    @Override
    public Livro buscarLivroPorTitulo(String titulo){
        for(Livro l : this.acervo){
            if(l.getNome().equalsIgnoreCase(titulo)){
                return l;
            }
        }

        return null;
    }

    @Override
    public ArrayList<Livro> listarLivros(){
        return new ArrayList<>(this.acervo);
    }

    @Override
    public boolean emprestarLivro(String titulo){
        Livro livro = buscarLivroPorTitulo(titulo);

        if(livro != null && livro.getDisponivel()){
            livro.setDisponivel(false);
            return true;
        }

        return false;
    }

    @Override
    public boolean devolverLivro(String titulo){
        Livro livro = buscarLivroPorTitulo(titulo);

        if(livro != null && !livro.getDisponivel()){
            livro.setDisponivel(true);
            return true;
        }

        return false;
    }

    @Override
    public ArrayList<Livro> listarLivrosDisponiveis(){
        ArrayList<Livro> disponiveis = new ArrayList<>();

        for(Livro l : this.acervo){
            if(l.getDisponivel()){
                disponiveis.add(l);
            }
        }

        return disponiveis;
    }

    @Override
    public ArrayList<Livro> listarLivrosEmprestados(){
        ArrayList<Livro> emprestados = new ArrayList<>();

        for(Livro l : this.acervo){
            if(!l.getDisponivel()){
                emprestados.add(l);
            }
        }

        return emprestados;
    }

}
