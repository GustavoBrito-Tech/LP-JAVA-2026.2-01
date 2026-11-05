package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio11;

import java.util.List;

public interface TiturecoInterface {
    boolean cadastrarAtrativo(AtrativoTuristico atrativo);
    List<AtrativoTuristico> pesquisarAtrativosDaCidade(String cidade);
    List<AtrativoTuristico> listarTodosAtrativos();
    boolean apagarAtrativo(String nome, String cidade, String estado);
}