package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio15;

import java.util.ArrayList;
import java.util.List;

public class MeuSistemaGerenciaDeAtletas implements SistemaGerenciaDeAtletas {
    private List<Atleta> atletas;

    public MeuSistemaGerenciaDeAtletas() {
        this.atletas = new ArrayList<>();
    }

    public boolean cadastrarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
        for (Atleta a : this.atletas) {
            if (a.getCodigo().equals(codigoAtleta)) {
                a.cadastraTelefone(tel);
                return true;
            }
        }
        return false;
    }

    @Override
    public void cadastrarAtleta(String codigoAtleta, int idade, List<Telefone> telefones) throws AtletaJaExisteException{
        for(Atleta A: this.atletas){
            if(A.getCodigo().equals(codigoAtleta)){
                throw new AtletaJaExisteException("Já existe um atleta cadastrado com o códgio " + codigoAtleta);
            }

        }
        Atleta novoAtleta = new Atleta(codigoAtleta, idade, telefones);
        this.atletas.add(novoAtleta);
    }

    @Override
    public List<Atleta> pesquisarAtletasComIdadeEntre(int idadeInferior, int idadeSuperior) {
        List<Atleta> idadeEntre = new ArrayList<>();
        for (Atleta A : this.atletas) {
            if (A.getIdade() > idadeInferior && A.getIdade() < idadeInferior) {
                idadeEntre.add(A);
            }
        }
        return idadeEntre;
    }

    @Override
    public boolean apagarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
        for(Atleta A: this.atletas){
            if (A.getCodigo().equals(codigoAtleta)){
                return A.getTelefones().remove(tel);
            }
        }
        return false;
    }

    @Override
    public int pesquisarMaiorIdadeDosAtletas() {
        int maiorIdade = 0;
        if(this.atletas != null){
            for(Atleta A: this.atletas){
                if(A.getIdade() > maiorIdade){
                    maiorIdade = A.getIdade();
                }
            }
            return maiorIdade;
        }
        else{
            return maiorIdade;
        }
    }

}
.