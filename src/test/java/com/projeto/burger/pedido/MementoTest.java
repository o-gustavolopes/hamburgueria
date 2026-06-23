package com.projeto.burger.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MementoTest {

    @Test
    @DisplayName("Desfazer restaura o estado salvo do pedido")
    void desfazerVoltaAoEstadoSalvo() {
        Pedido pedido = new Pedido(new Cliente("Nina", "5555-1234"));
        Historico historico = new Historico();

        pedido.adicionarItem(new Lanche("X-Bacon", 20.0));
        historico.salvar(pedido.salvar());

        pedido.adicionarItem(new Bebida("Refrigerante", 6.0));
        assertEquals(2, pedido.getItens().size());

        pedido.restaurar(historico.desfazer());

        assertEquals(1, pedido.getItens().size());
        assertEquals("X-Bacon", pedido.getItens().get(0).getDescricao());
    }
}
