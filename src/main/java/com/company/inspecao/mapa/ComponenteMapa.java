package com.company.inspecao.mapa;

public class ComponenteMapa implements ServicoMapa {

    @Override
    public String encontrarLocalizacao(String localizacao) {
        return "Essa localizacao " + localizacao + " fica no predio 2";
    }
}
