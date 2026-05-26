package com.company.inspecao.defeito;

public class Defeito implements ServicoDefeito {

    @Override
    public void registrarDefeito(String defeito) {
        System.out.println("Defeito registrado: " + defeito);
    }

    @Override
    public String obterDetalhesDefeito() {
        return "Equipamento quebrado";
    }
}
