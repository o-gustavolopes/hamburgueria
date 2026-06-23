package com.projeto.burger.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DecoratorTest {

    @Test
    @DisplayName("Adicionais empilhados somam preço sobre o lanche base")
    void adicionaisSomamPreco() {
        Lanche xSalada = new Lanche("X-Salada", 18.0);
        Lanche decorado = new ComBacon(new ComCheddar(xSalada));

        assertEquals(25.5, decorado.getPreco(), 0.001);
    }

    @Test
    @DisplayName("Descrição lista o lanche base e cada adicional")
    void descricaoListaAdicionais() {
        Lanche decorado = new ComBacon(new ComCheddar(new Lanche("X-Salada", 18.0)));

        String descricao = decorado.getDescricao();
        assertTrue(descricao.contains("X-Salada"), descricao);
        assertTrue(descricao.contains("Cheddar"), descricao);
        assertTrue(descricao.contains("Bacon"), descricao);
    }

    @Test
    @DisplayName("Um adicional decorado continua sendo um ItemPedido no Pedido")
    void lancheDecoradoEntraNoPedido() {
        Pedido pedido = new Pedido(new Cliente("Bia", "8888-0000"));
        pedido.adicionarItem(new ComOvo(new Lanche("X-Burger", 15.0)));

        assertEquals(17.5, pedido.getTotal(), 0.001);
    }
}
