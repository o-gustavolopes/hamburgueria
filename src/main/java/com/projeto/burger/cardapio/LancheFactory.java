package com.projeto.burger.cardapio;

import com.projeto.burger.dominio.Lanche;

public class LancheFactory {

    public Lanche criar(TipoLanche tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de lanche não informado.");
        }
        return switch (tipo) {
            case X_BURGER -> new Lanche("X-Burger", 15.0);
            case X_SALADA -> new Lanche("X-Salada", 18.0);
            case X_BACON  -> new Lanche("X-Bacon", 20.0);
            case X_TUDO   -> new Lanche("X-Tudo", 25.0);
            case X_VEGGIE -> new Lanche("X-Veggie", 19.0);
        };
    }
}
