package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Acompanhamento;
import com.projeto.burger.dominio.Bebida;
import com.projeto.burger.dominio.Cliente;
import com.projeto.burger.dominio.ItemPedido;
import com.projeto.burger.dominio.Lanche;
import com.projeto.burger.dominio.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {

    private Cliente cliente;
    private Lanche lanche;
    private final List<ItemPedido> itensExtras = new ArrayList<>();
    private String observacao = "";

    public PedidoBuilder paraCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public PedidoBuilder comLanche(Lanche lanche) {
        this.lanche = lanche;
        return this;
    }

    public PedidoBuilder comBebida(Bebida bebida) {
        itensExtras.add(bebida);
        return this;
    }

    public PedidoBuilder comAcompanhamento(Acompanhamento acompanhamento) {
        itensExtras.add(acompanhamento);
        return this;
    }

    public PedidoBuilder comItem(ItemPedido item) {
        itensExtras.add(item);
        return this;
    }

    public PedidoBuilder comObservacao(String observacao) {
        this.observacao = observacao;
        return this;
    }

    public Pedido build() {
        if (cliente == null) {
            throw new IllegalStateException("Pedido sem cliente.");
        }
        if (lanche == null) {
            throw new IllegalStateException("Pedido precisa de pelo menos um lanche.");
        }
        Pedido pedido = new Pedido(cliente);
        pedido.adicionarItem(lanche);
        for (ItemPedido item : itensExtras) {
            pedido.adicionarItem(item);
        }
        pedido.setObservacao(observacao);
        return pedido;
    }
}
