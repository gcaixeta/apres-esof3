package org.example;

import com.company.inspecao.defeito.Defeito;
import com.company.inspecao.equipe.Equipe;
import com.company.inspecao.inspecao.InspecaoSeguranca;
import com.company.inspecao.mapa.ComponenteMapa;
import com.company.inspecao.terminal.OutputTerminal;
import com.company.inspecao.terminal.Terminal;

public class Main {
    public static void main(String[] args) {
        Terminal terminal = new Terminal(
                new InspecaoSeguranca(),
                new Equipe(),
                new Defeito(),
                new ComponenteMapa()
        );

        OutputTerminal output = terminal.processarInspecao();
        System.out.println(output);

    }
}
