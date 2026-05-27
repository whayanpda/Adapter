package org.example;

public class Inimigo {
    private String nome;
    private ITarget dano;
    private DanoAdapter sistemaAntigo;

    public Inimigo(String nome) {
        this.nome = nome;
        this.dano = new DanoCombate();
        this.sistemaAntigo = new DanoAdapter(dano);
    }

    public void receberAtaque(int pontosDano) {
        dano.setDanoAplicado(pontosDano);
        sistemaAntigo.salvarDanoComoDados();
    }

    public int getDanoRegistrado() {
        return dano.getDanoAplicado();
    }

    public int getQuantidadeDadosLegados() {
        return sistemaAntigo.getQuantidadeDados();
    }

    public int getLadosDadosLegados() {
        return sistemaAntigo.getLadosDoDado();
    }
}
