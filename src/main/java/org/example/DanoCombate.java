package org.example;

public class DanoCombate implements ITarget {
    private int dano;

    @Override
    public int getDanoAplicado() {
        return this.dano;
    }

    @Override
    public void setDanoAplicado(int dano) {
        this.dano = dano;
    }
}