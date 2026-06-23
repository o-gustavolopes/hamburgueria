package com.projeto.burger.dominio;

import com.projeto.burger.pedido.EstadoPedido;
import com.projeto.burger.pedido.EstadoRecebido;
import com.projeto.burger.pedido.ObservadorPedido;
import com.projeto.burger.pedido.PedidoMemento;
import com.projeto.burger.preco.EstrategiaPreco;
import com.projeto.burger.relatorio.VisitanteItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final Cliente cliente;
    private final List<ItemPedido> itens = new ArrayList<>();
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    private EstadoPedido estado = new EstadoRecebido();
    private String observacao = "";
    private boolean cancelado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double getTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public double calcularTotal(EstrategiaPreco estrategia) {
        return estrategia.calcular(this);
    }

    public Pedido clonar() {
        Pedido copia = new Pedido(cliente);
        copia.itens.addAll(this.itens);
        copia.observacao = this.observacao;
        return copia;
    }

    public PedidoMemento salvar() {
        return new PedidoMemento(itens);
    }

    public void restaurar(PedidoMemento memento) {
        itens.clear();
        itens.addAll(memento.getItensSalvos());
    }

    public void aceitar(VisitanteItem visitante) {
        for (ItemPedido item : itens) {
            item.aceitar(visitante);
        }
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getStatus() {
        return estado.getNome();
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void avancar() {
        estado.avancar(this);
    }

    public void definirEstado(EstadoPedido novoEstado) {
        this.estado = novoEstado;
        notificarObservadores();
    }

    public void adicionarObservador(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void removerObservador(ObservadorPedido observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores() {
        for (ObservadorPedido observador : observadores) {
            observador.atualizar(this);
        }
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public boolean isCancelado() {
        return cancelado;
    }

    public void setCancelado(boolean cancelado) {
        this.cancelado = cancelado;
    }
}
