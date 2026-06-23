package com.projeto.burger.pagamento;

public class GatewayPixExterno {

    private boolean cobrancaAcionada;

    public String cobrar(long valorEmCentavos, String chavePix) {
        this.cobrancaAcionada = true;
        return valorEmCentavos > 0 ? "APROVADO" : "RECUSADO";
    }

    public boolean isCobrancaAcionada() {
        return cobrancaAcionada;
    }
}
