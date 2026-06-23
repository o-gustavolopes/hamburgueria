package com.projeto.burger.pagamento;

public class PagamentoPixAdapter implements IPagamento {

    private final GatewayPixExterno gateway;
    private final String chavePix;

    public PagamentoPixAdapter(GatewayPixExterno gateway, String chavePix) {
        this.gateway = gateway;
        this.chavePix = chavePix;
    }

    @Override
    public boolean pagar(double valor) {
        long valorEmCentavos = Math.round(valor * 100);
        String status = gateway.cobrar(valorEmCentavos, chavePix);
        return "APROVADO".equals(status);
    }
}
