package com.projeto.burger.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EstadoPedidoTest {

    private Pedido novoPedido() {
        Pedido pedido = new Pedido(new Cliente("Diana", "6666-0000"));
        pedido.adicionarItem(new Lanche("X-Burger", 15.0));
        return pedido;
    }

    @Test
    @DisplayName("Pedido começa no estado Recebido")
    void comecaRecebido() {
        assertEquals("Recebido", novoPedido().getStatus());
    }

    @Test
    @DisplayName("avancar() percorre as transições válidas em ordem")
    void percorreTransicoesValidas() {
        Pedido pedido = novoPedido();

        pedido.avancar();
        assertEquals("EmPreparo", pedido.getStatus());

        pedido.avancar();
        assertEquals("Pronto", pedido.getStatus());

        pedido.avancar();
        assertEquals("Entregue", pedido.getStatus());
    }

    @Test
    @DisplayName("Avançar a partir de Entregue lança exceção (transição inválida)")
    void transicaoInvalidaLancaExcecao() {
        Pedido pedido = novoPedido();
        pedido.avancar();
        pedido.avancar();
        pedido.avancar();

        assertThrows(IllegalStateException.class, pedido::avancar);
    }
}
