package com.company.inspecao.equipe;

public class Equipe implements ServicoEquipe {

    @Override
    public String obterInspetor(String inspetor) {
        return inspetor;
    }

    @Override
    public String gerarConta() {
        return "Conta-100";
    }
}
