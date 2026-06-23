package com.projeto.burger.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrototypeTest {

    @Test
    @DisplayName("Clone tem os mesmos itens do original")
    void cloneTemMesmosItens() {
        Pedido favorito = new Pedido(new Cliente("Otto", "1212-3434"));
        favorito.adicionarItem(new Lanche("X-Bacon", 20.0));
        favorito.adicionarItem(new Bebida("Refrigerante", 6.0));

        Pedido clone = favorito.clonar();

        assertNotSame(favorito, clone);
        assertEquals(2, clone.getItens().size());
        assertEquals(favorito.getTotal(), clone.getTotal(), 0.001);
    }

    @Test
    @DisplayName("Alterar o clone não altera o original (cópia independente)")
    void alterarCloneNaoAfetaOriginal() {
        Cliente cliente = new Cliente("Otto", "1212-3434");
        Pedido favorito = new Pedido(cliente);
        favorito.adicionarItem(new Lanche("X-Bacon", 20.0));
        cliente.setPedidoFavorito(favorito);

        Pedido novo = cliente.getPedidoFavorito().clonar();
        novo.adicionarItem(new Bebida("Suco", 7.0));

        assertEquals(2, novo.getItens().size());
        assertEquals(1, favorito.getItens().size());
    }
}
