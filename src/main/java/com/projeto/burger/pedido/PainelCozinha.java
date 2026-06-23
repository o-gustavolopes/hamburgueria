package com.projeto.burger.pedido;

import com.projeto.burger.dominio.Pedido;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PainelCozinha implements ObservadorPedido {

    private final List<String> historicoStatus = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido) {
        historicoStatus.add(pedido.getStatus());
    }

    public List<String> getHistoricoStatus() {
        return Collections.unmodifiableList(historicoStatus);
    }
}
