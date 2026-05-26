package com.company.inspecao.terminal;

import com.company.inspecao.defeito.ServicoDefeito;
import com.company.inspecao.inspecao.ServicoInspecao;
import com.company.inspecao.mapa.ServicoMapa;
import com.company.inspecao.equipe.ServicoEquipe;

public class Terminal {

    private final ServicoInspecao inspecaoSeguranca;
    private final ServicoEquipe servicoEquipe;
    private final ServicoDefeito servicoDefeito;
    private final ServicoMapa servicoMapa;

    public Terminal(
            ServicoInspecao inspecaoSeguranca,
            ServicoEquipe servicoEquipe,
            ServicoDefeito servicoDefeito,
            ServicoMapa servicoMapa
    ) {
        this.inspecaoSeguranca = inspecaoSeguranca;
        this.servicoEquipe = servicoEquipe;
        this.servicoDefeito = servicoDefeito;
        this.servicoMapa = servicoMapa;
    }

    public OutputTerminal processarInspecao() {
        System.out.println("=== Iniciando processo de inspecao ===");

        inspecaoSeguranca.iniciarInspecao();
        inspecaoSeguranca.entradaDeDados();
        String idInspecao = inspecaoSeguranca.gerarIdInspecao();
        System.out.println("ID da inspecao: " + idInspecao);

        String inspetor = servicoEquipe.obterInspetor(inspecaoSeguranca.gerarInspetor());
        String conta = servicoEquipe.gerarConta();
        System.out.println("Inspetor: " + inspetor);
        System.out.println("Conta: " + conta);

        String localizacao = inspecaoSeguranca.gerarLocalizacao();
        System.out.println("Localizacao: " + localizacao);

        servicoDefeito.registrarDefeito("Tubo rachado");
        String detalhesDefeito = servicoDefeito.obterDetalhesDefeito();
        System.out.println("Detalhes do defeito: " + detalhesDefeito);

        String localizacaoMapa = servicoMapa.encontrarLocalizacao(localizacao);
        System.out.println("Localizacao no mapa: " + localizacaoMapa);

        System.out.println("=== Processo de inspecao concluido ===");

        return new OutputTerminal(idInspecao, conta);
    }
}
