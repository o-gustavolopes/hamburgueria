package com.projeto.burger.config;

public class ConfiguracaoLoja {

    private static ConfiguracaoLoja instancia;

    private String nomeLoja = "Burger do Zé";
    private double taxaServico = 0.10;
    private double percentualDescontoHappyHour = 0.15;

    private ConfiguracaoLoja() {
    }

    public static ConfiguracaoLoja getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoLoja();
        }
        return instancia;
    }

    public String getNomeLoja() {
        return nomeLoja;
    }

    public void setNomeLoja(String nomeLoja) {
        this.nomeLoja = nomeLoja;
    }

    public double getTaxaServico() {
        return taxaServico;
    }

    public void setTaxaServico(double taxaServico) {
        this.taxaServico = taxaServico;
    }

    public double getPercentualDescontoHappyHour() {
        return percentualDescontoHappyHour;
    }

    public void setPercentualDescontoHappyHour(double percentualDescontoHappyHour) {
        this.percentualDescontoHappyHour = percentualDescontoHappyHour;
    }
}
