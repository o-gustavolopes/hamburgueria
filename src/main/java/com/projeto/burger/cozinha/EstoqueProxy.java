package com.projeto.burger.cozinha;

import java.util.HashMap;
import java.util.Map;

public class EstoqueProxy implements IEstoque {

    private final EstoqueReal real;
    private final Map<String, Boolean> cache = new HashMap<>();

    public EstoqueProxy(EstoqueReal real) {
        this.real = real;
    }

    @Override
    public boolean temDisponibilidade(String item) {
        return cache.computeIfAbsent(item, real::temDisponibilidade);
    }
}
