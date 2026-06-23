package com.projeto.burger.cardapio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Cardapio;
import com.projeto.burger.dominio.ItemPedido;
import com.projeto.burger.dominio.Lanche;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IteradorCardapioTest {

    @Test
    @DisplayName("Itera todos os itens do cardápio na ordem de inserção")
    void iteraNaOrdem() {
        Cardapio cardapio = new Cardapio();
        cardapio.adicionar(new Lanche("X-Bacon", 20.0));
        cardapio.adicionar(new Bebida("Refrigerante", 6.0));
        cardapio.adicionar(new Lanche("X-Salada", 18.0));

        List<String> visitados = new ArrayList<>();
        IteradorCardapio it = cardapio.criarIterator();
        while (it.temProximo()) {
            ItemPedido item = it.proximo();
            visitados.add(item.getDescricao());
        }

        assertEquals(List.of("X-Bacon", "Refrigerante", "X-Salada"), visitados);
    }

    @Test
    @DisplayName("Iterador de cardápio vazio não tem próximo")
    void cardapioVazio() {
        assertFalse(new Cardapio().criarIterator().temProximo());
    }
}
