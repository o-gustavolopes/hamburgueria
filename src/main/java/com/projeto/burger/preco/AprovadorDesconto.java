package com.projeto.burger.preco;

public abstract class AprovadorDesconto {

    protected AprovadorDesconto proximo;

    public AprovadorDesconto encadear(AprovadorDesconto proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract String aprovar(double percentualDesconto);

    protected String encaminhar(double percentualDesconto) {
        if (proximo == null) {
            throw new IllegalStateException(
                    "Nenhum aprovador com alçada para " + percentualDesconto + "%.");
        }
        return proximo.aprovar(percentualDesconto);
    }
}
