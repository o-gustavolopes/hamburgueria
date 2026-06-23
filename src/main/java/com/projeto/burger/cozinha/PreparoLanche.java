package com.projeto.burger.cozinha;

import java.util.ArrayList;
import java.util.List;

public abstract class PreparoLanche {

    public final List<String> preparar() {
        List<String> etapas = new ArrayList<>();
        etapas.add(montarPao());
        etapas.add(grelhar());
        etapas.add(finalizar());
        return etapas;
    }

    protected String montarPao() {
        return "Montar o pão";
    }

    protected abstract String grelhar();

    protected String finalizar() {
        return "Embalar para entrega";
    }
}
