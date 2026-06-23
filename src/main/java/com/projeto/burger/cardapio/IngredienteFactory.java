package com.projeto.burger.cardapio;

import java.util.HashMap;
import java.util.Map;

public class IngredienteFactory {

    private final Map<String, Ingrediente> cache = new HashMap<>();

    public Ingrediente obter(String nome) {
        return cache.computeIfAbsent(nome, Ingrediente::new);
    }

    public int quantidadeCriada() {
        return cache.size();
    }
}
