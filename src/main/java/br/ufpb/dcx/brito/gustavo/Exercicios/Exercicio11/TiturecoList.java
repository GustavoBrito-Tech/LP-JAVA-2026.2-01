package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio11;

import java.util.ArrayList;
import java.util.List;

public class TiturecoList implements TiturecoInterface {
    private List<AtrativoTuristico> atrativos;

    public TiturecoList() {
        this.atrativos = new ArrayList<>();
    }

    @Override
    public boolean cadastrarAtrativo(AtrativoTuristico atrativo) {
        if (!atrativos.contains(atrativo)) {
            atrativos.add(atrativo);
            return true;
        }
        return false;
    }

    @Override
    public List<AtrativoTuristico> pesquisarAtrativosDaCidade(String cidade) {
        List<AtrativoTuristico> resultado = new ArrayList<>();
        for (AtrativoTuristico a : atrativos) {
            if (a.getCidade().equalsIgnoreCase(cidade)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    @Override
    public List<AtrativoTuristico> listarTodosAtrativos() {
        return new ArrayList<>(atrativos);
    }

    @Override
    public boolean apagarAtrativo(String nome, String cidade, String estado) {
        AtrativoTuristico busca = new AtrativoTuristico(nome, cidade, estado);
        return atrativos.remove(busca);
    }
}