package com.projeto.burger.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.ComBacon;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PedidoBuilderTest {

    private final Cliente cliente = new Cliente("Carlos", "7777-0000");

    @Test
    @DisplayName("Builder monta pedido com os itens esperados")
    void montaPedidoComOsItens() {
        Pedido pedido = new PedidoBuilder()
                .paraCliente(cliente)
                .comLanche(new ComBacon(new Lanche("X-Salada", 18.0)))
                .comBebida(new Bebida("Refrigerante", 6.0))
                .comAcompanhamento(new Acompanhamento("Batata", 9.0))
                .comObservacao("sem cebola")
                .build();

        assertEquals(3, pedido.getItens().size());

        assertEquals(37.0, pedido.getTotal(), 0.001);
        assertEquals("sem cebola", pedido.getObservacao());
        assertEquals(cliente, pedido.getCliente());
    }

    @Test
    @DisplayName("Pedido sem lanche lança exceção no build()")
    void pedidoSemLancheFalha() {
        PedidoBuilder builder = new PedidoBuilder()
                .paraCliente(cliente)
                .comBebida(new Bebida("Suco", 7.0));

        IllegalStateException ex =
                assertThrows(IllegalStateException.class, builder::build);
        assertTrue(ex.getMessage().toLowerCase().contains("lanche"), ex.getMessage());
    }

    @Test
    @DisplayName("Pedido sem cliente lança exceção no build()")
    void pedidoSemClienteFalha() {
        PedidoBuilder builder = new PedidoBuilder()
                .comLanche(new Lanche("X-Burger", 15.0));

        assertThrows(IllegalStateException.class, builder::build);
    }
}
