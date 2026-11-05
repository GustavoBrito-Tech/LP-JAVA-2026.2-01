package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio11;


public class Praia extends AtrativoTuristico {
    public static final String TIPO_SURF = "Própria para Surf";
    public static final String TIPO_BANHO = "Própria para Banho";
    public static final String TIPO_FAMILIA = "Ideal para Família";
    public static final String TIPO_DESERTA = "Deserta / Selvagem";

    private String tipoPraia;
    private boolean possuiBarracas;

    public Praia() {
        super();
    }

    public Praia(String nome, String cidade, String estado, String tipoPraia, boolean possuiBarracas) {
        super(nome, cidade, estado);
        this.tipoPraia = tipoPraia;
        this.possuiBarracas = possuiBarracas;
    }

    public String getTipoPraia() {
        return tipoPraia;
    }

    public void setTipoPraia(String tipoPraia) {
        this.tipoPraia = tipoPraia;
    }

    public boolean isPossuiBarracas() {
        return possuiBarracas;
    }

    public void setPossuiBarracas(boolean possuiBarracas) {
        this.possuiBarracas = possuiBarracas;
    }

    @Override
    public String toString() {
        return "Praia: " + getNome() + " | Cidade: " + getCidade() + " - " + getEstado() +
                " | Tipo: " + tipoPraia + " | Barracas: " + (possuiBarracas ? "Sim" : "Não");
    }
}