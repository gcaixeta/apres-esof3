package com.company.inspecao.inspecao;

import java.util.Scanner;

public class InspecaoSeguranca implements ServicoInspecao {

    private static final Scanner scanner = new Scanner(System.in);

    private String estadoAtual;
    private String detalhes;

    @Override
    public void iniciarInspecao() {
        System.out.println("Inspecao iniciada");
    }

    @Override
    public String gerarIdInspecao() {
        return "INSP-001";
    }

    @Override
    public String gerarLocalizacao() {
        return "Localizacao qualquer onde a situacao esta " + estadoAtual;
    }

    @Override
    public void entradaDeDados() {
        System.out.println("Qual o estado atual?");
        String estadoAtual = scanner.nextLine();
        setEstadoAtual(estadoAtual);

        System.out.println("Quais os detalhes?");
        String detalhes = scanner.nextLine();
        setDetalhes(detalhes);
    }

    @Override
    public String gerarInspetor() {
        return "Novo inspetor para avaliar " + estadoAtual;
    }

    public String getEstadoAtual() {
        return estadoAtual;
    }

    public void setEstadoAtual(String estadoAtual) {
        this.estadoAtual = estadoAtual;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }
}
