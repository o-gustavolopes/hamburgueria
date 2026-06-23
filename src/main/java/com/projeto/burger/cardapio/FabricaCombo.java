package com.projeto.burger.cardapio;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Combo;
import com.projeto.burger.dominio.Lanche;

public interface FabricaCombo {

    Lanche criarLanche();

    Bebida criarBebida();

    Acompanhamento criarAcompanhamento();

    default Combo montarCombo(String nome) {
        return new Combo(nome)
                .adicionar(criarLanche())
                .adicionar(criarBebida())
                .adicionar(criarAcompanhamento());
    }
}
