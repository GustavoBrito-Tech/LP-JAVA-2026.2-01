package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio10;

import java.util.ArrayList;
import java.util.List;

public class MeuSistemaGerenciaDeTempo implements SistemaGerenciaDeTempo {
    private List<Tarefa> tarefas;


    public MeuSistemaGerenciaDeTempo() {
        this.tarefas = new ArrayList<>();
    }


    @Override
    public List<Tarefa> pesquisarTarefasDaCategoria(String categoria) {
        List<Tarefa> tarefasPesq = new ArrayList<>();
        for (Tarefa tarefa : this.tarefas) {
            if (tarefa.getCategoria().equals(categoria)) {
                tarefasPesq.add(tarefa);
            }
        }
        return tarefasPesq;
    }

    @Override
    public void cadastrarTarefa(String descricao, String categoria, int tempoEmMinutos){
        Tarefa novaTarefa = new Tarefa(descricao, categoria, tempoEmMinutos);
        this.tarefas.add(novaTarefa);
    }

    @Override
    public List<Tarefa> pesquisarTarefasQueDuraramMaisDe (int tempoEmMinutos){
        List<Tarefa> tarefasQueDuramMaisDe = new ArrayList<Tarefa>();
        for (Tarefa t: this.tarefas){
            if(tempoEmMinutos < t.getTempoTarefaEmMinutos()){
                tarefasQueDuramMaisDe.add(t);
            }
        }
        return tarefasQueDuramMaisDe;
    }

    @Override
    public int calcularTempoTotalDeTarefasDaCategoria(String categoriaTarefa){
        int tempoTotal = 0;
        for(Tarefa f: this.tarefas){
            if(f.getCategoria().equals(categoriaTarefa)){
                tempoTotal += f.getTempoTarefaEmMinutos();
            }
        }
        return tempoTotal;
    }

    @Override
    public int calcularTempoTotalDeTarefasComDescricao(String descricaoTarefa){
        int tempoTotal = 0;
        for(Tarefa f: this.tarefas){
            if(f.getDescricao().equals(descricaoTarefa)){
                tempoTotal += f.getTempoTarefaEmMinutos();
            }
        }
        return tempoTotal;
    }

    @Override
    public List<Tarefa> pesquisarTarefasPorDescricao(String descricao){
        List<Tarefa> tarefasDescricao = new ArrayList<Tarefa>();
        for (Tarefa t: this.tarefas){
            if(t.getDescricao().equals(descricao)){
                tarefasDescricao.add(t);
            }
        }
        return tarefasDescricao;
    }
}