package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio8.Biblioteca;

public class TesteBiblioteca {
    public class Main {
        public static void main(String[] args) {

            SistemaBiblioteca biblioteca = new MeuSistemaDeBiblioteca();

            Livro livro1 = new Livro(
                    "Fantasia",
                    12,
                    "Harry Potter",
                    "J. K. Rowling",
                    "Um jovem descobre que é um bruxo.",
                    "Rocco",
                    true
            );

            Livro livro2 = new Livro(
                    "Ficção científica",
                    14,
                    "Duna",
                    "Frank Herbert",
                    "Uma história sobre um planeta desértico.",
                    "Aleph",
                    true
            );

            biblioteca.adicionarLivro(livro1);
            biblioteca.adicionarLivro(livro2);

            for (Livro livro : biblioteca.listarLivros()) {
                System.out.println(livro);
            }
        }
    }
}
