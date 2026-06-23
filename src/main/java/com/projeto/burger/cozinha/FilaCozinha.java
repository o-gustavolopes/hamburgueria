package com.projeto.burger.cozinha;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class FilaCozinha {

    private final List<ComandoCozinha> pendentes = new ArrayList<>();
    private final Deque<ComandoCozinha> executados = new ArrayDeque<>();

    public void enfileirar(ComandoCozinha comando) {
        pendentes.add(comando);
    }

    public void processar() {
        for (ComandoCozinha comando : pendentes) {
            comando.executar();
            executados.push(comando);
        }
        pendentes.clear();
    }

    public void desfazerUltimo() {
        if (!executados.isEmpty()) {
            executados.pop().desfazer();
        }
    }

    public int pendentesNaFila() {
        return pendentes.size();
    }
}
