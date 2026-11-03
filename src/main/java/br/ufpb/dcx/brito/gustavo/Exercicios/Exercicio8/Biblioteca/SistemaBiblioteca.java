package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio8.Biblioteca;

import java.util.ArrayList;

public interface SistemaBiblioteca {
    void adicionarLivro(Livro livro);
    void removerLivro(String titulo);
    Livro buscarLivroPorTitulo(String titulo);
    ArrayList<Livro> listarLivros();
    boolean emprestarLivro(String titulo);
    boolean devolverLivro(String titulo);
    ArrayList<Livro> listarLivrosDisponiveis();
    ArrayList<Livro> listarLivrosEmprestados();
}
