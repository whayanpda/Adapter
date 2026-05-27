package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DanoAdapterTest {

    @Test
    void deveConverterDadosLegadosParaDanoAplicado() {
        ITarget danoCombate = new DanoCombate();
        DanoAdapter adapter = new DanoAdapter(danoCombate);

        adapter.setQuantidadeDados(3);
        adapter.setLadosDoDado(6);

        int danoCalculado = adapter.recuperarDanoCalculado();

        assertAll(
                () -> assertEquals(12, danoCalculado),
                () -> assertEquals(12, danoCombate.getDanoAplicado())
        );
    }

    @Test
    void deveConverterDanoLeveParaDadosLegados() {
        ITarget danoCombate = new DanoCombate();
        DanoAdapter adapter = new DanoAdapter(danoCombate);

        danoCombate.setDanoAplicado(19);
        adapter.salvarDanoComoDados();

        assertAll(
                () -> assertEquals(1, adapter.getQuantidadeDados()),
                () -> assertEquals(6, adapter.getLadosDoDado())
        );
    }

    @Test
    void deveConverterDanoMedioParaDadosLegados() {
        ITarget danoCombate = new DanoCombate();
        DanoAdapter adapter = new DanoAdapter(danoCombate);

        danoCombate.setDanoAplicado(20);
        adapter.salvarDanoComoDados();

        assertAll(
                () -> assertEquals(3, adapter.getQuantidadeDados()),
                () -> assertEquals(10, adapter.getLadosDoDado())
        );
    }

    @Test
    void deveConverterDanoMassivoParaDadosLegados() {
        ITarget danoCombate = new DanoCombate();
        DanoAdapter adapter = new DanoAdapter(danoCombate);

        danoCombate.setDanoAplicado(50);
        adapter.salvarDanoComoDados();

        assertAll(
                () -> assertEquals(5, adapter.getQuantidadeDados()),
                () -> assertEquals(20, adapter.getLadosDoDado())
        );
    }

    @Test
    void inimigoDeveRegistrarDanoEAtualizarSistemaLegado() {
        Inimigo inimigo = new Inimigo("Orc");

        inimigo.receberAtaque(35);

        assertAll(
                () -> assertEquals(35, inimigo.getDanoRegistrado()),
                () -> assertEquals(3, inimigo.getQuantidadeDadosLegados()),
                () -> assertEquals(10, inimigo.getLadosDadosLegados())
        );
    }
}
