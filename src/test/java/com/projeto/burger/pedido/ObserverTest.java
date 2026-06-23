package com.projeto.burger.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ObserverTest {

    private static class ObservadorFake implements ObservadorPedido {
        boolean notificado = false;
        int contador = 0;
        String ultimoStatus;

        @Override
        public void atualizar(Pedido pedido) {
            notificado = true;
            contador++;
            ultimoStatus = pedido.getStatus();
        }
    }

    private Pedido novoPedido() {
        Pedido pedido = new Pedido(new Cliente("Eva", "5555-0000"));
        pedido.adicionarItem(new Lanche("X-Salada", 18.0));
        return pedido;
    }

    @Test
    @DisplayName("Observer registrado é notificado a cada transição de estado")
    void observerRecebeNotificacao() {
        Pedido pedido = novoPedido();
        ObservadorFake fake = new ObservadorFake();
        pedido.adicionarObservador(fake);

        pedido.avancar();

        assertTrue(fake.notificado);
        assertEquals(1, fake.contador);
        assertEquals("EmPreparo", fake.ultimoStatus);

        pedido.avancar();
        assertEquals(2, fake.contador);
        assertEquals("Pronto", fake.ultimoStatus);
    }

    @Test
    @DisplayName("Todos os observers registrados recebem a notificação")
    void todosObserversSaoNotificados() {
        Pedido pedido = novoPedido();
        ObservadorCliente cliente = new ObservadorCliente();
        PainelCozinha painel = new PainelCozinha();
        pedido.adicionarObservador(cliente);
        pedido.adicionarObservador(painel);

        pedido.avancar();
        pedido.avancar();

        assertEquals(2, cliente.getNotificacoesRecebidas());
        assertEquals("Pronto", cliente.getUltimoStatus());
        assertEquals(java.util.List.of("EmPreparo", "Pronto"),
                painel.getHistoricoStatus());
    }

    @Test
    @DisplayName("Observer removido não recebe mais notificações")
    void observerRemovidoNaoRecebe() {
        Pedido pedido = novoPedido();
        ObservadorFake fake = new ObservadorFake();
        pedido.adicionarObservador(fake);
        pedido.removerObservador(fake);

        pedido.avancar();

        assertFalse(fake.notificado);
        assertEquals(0, fake.contador);
    }
}
