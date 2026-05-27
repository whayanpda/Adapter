package org.example;

public class DanoAdapter extends CalculadorDanoAntigo {
    private ITarget danoCombate;

    public DanoAdapter(ITarget danoCombate) {
        this.danoCombate = danoCombate;
    }

    public int recuperarDanoCalculado() {
        int danoMedioCalculado = this.getQuantidadeDados() * (this.getLadosDoDado() / 2 + 1);
        danoCombate.setDanoAplicado(danoMedioCalculado);

        return danoCombate.getDanoAplicado();
    }

    public void salvarDanoComoDados() {
        int danoAtual = danoCombate.getDanoAplicado();

        if (danoAtual >= 50) {
            this.setQuantidadeDados(5);
            this.setLadosDoDado(20);
        } else if (danoAtual >= 20) {
            this.setQuantidadeDados(3);
            this.setLadosDoDado(10);
        } else {
            this.setQuantidadeDados(1);
            this.setLadosDoDado(6);
        }
    }
}
