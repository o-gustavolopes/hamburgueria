package com.projeto.burger.cozinha;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Cozinha;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FilaCozinhaTest {

    private Pedido pedidoCom(String lanche) {
        Pedido pedido = new Pedido(new Cliente("Igor", "1111-0000"));
        pedido.adicionarItem(new Lanche(lanche, 15.0));
        return pedido;
    }

    @Test
    @DisplayName("Processar a fila executa os comandos e prepara os pedidos")
    void processarPreparaPedidos() {
        Cozinha cozinha = new Cozinha("Cozinha 1");
        FilaCozinha fila = new FilaCozinha();
        Pedido p1 = pedidoCom("X-Bacon");
        Pedido p2 = pedidoCom("X-Salada");

        fila.enfileirar(new PrepararLancheCommand(cozinha, p1));
        fila.enfileirar(new PrepararLancheCommand(cozinha, p2));
        fila.processar();

        assertEquals("Pronto", p1.getStatus());
        assertEquals("Pronto", p2.getStatus());
    }

    @Test
    @DisplayName("Desfazer reverte o último comando executado")
    void desfazerRevertorUltimo() {
        Cozinha cozinha = new Cozinha("Cozinha 1");
        FilaCozinha fila = new FilaCozinha();
        Pedido p1 = pedidoCom("X-Bacon");
        Pedido p2 = pedidoCom("X-Salada");

        fila.enfileirar(new PrepararLancheCommand(cozinha, p1));
        fila.enfileirar(new PrepararLancheCommand(cozinha, p2));
        fila.processar();

        fila.desfazerUltimo();

        assertEquals("Pronto", p1.getStatus());
        assertEquals("Recebido", p2.getStatus());
    }

    @Test
    @DisplayName("Comando de cancelamento é executável e reversível")
    void cancelarEDesfazer() {
        FilaCozinha fila = new FilaCozinha();
        Pedido pedido = pedidoCom("X-Tudo");

        fila.enfileirar(new CancelarPedidoCommand(pedido));
        fila.processar();
        assertTrue(pedido.isCancelado());

        fila.desfazerUltimo();
        assertFalse(pedido.isCancelado());
    }
}
