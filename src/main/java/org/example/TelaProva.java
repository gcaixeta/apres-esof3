package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaProva extends JFrame {

    private JComboBox<String> cbTipoMaquina;
    private JTextField txtChassi;
    private JTextField txtMarca;
    private JTextField txtForcaTracao;
    private JTextArea txtResultado;

    public TelaProva() {
        setTitle("Gerenciamento de Frota Agrícola");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();

        setVisible(true);
    }

    private void criarComponentes() {

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Painel superior
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tipo de Máquina
        gbc.gridx = 0;
        gbc.gridy = 0;
        painelFormulario.add(new JLabel("Tipo de Máquina:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cbTipoMaquina = new JComboBox<>(new String[]{
                "Trator Moderno",
                "Colheitadeira",
                "Pulverizador"
        });
        painelFormulario.add(cbTipoMaquina, gbc);

        // Chassi
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        painelFormulario.add(new JLabel("Chassi:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtChassi = new JTextField();
        painelFormulario.add(txtChassi, gbc);

        // Marca
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        painelFormulario.add(new JLabel("Marca:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtMarca = new JTextField();
        painelFormulario.add(txtMarca, gbc);

        // Força de Tração
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        painelFormulario.add(new JLabel("Força de Tração (Kg):"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtForcaTracao = new JTextField();
        painelFormulario.add(txtForcaTracao, gbc);

        // Botões
        JPanel painelBotoes = new JPanel(new GridLayout(1, 2, 10, 0));

        JButton btnCadastrar = new JButton("Cadastrar Máquina");
        JButton btnLerSensores = new JButton("Ler Sensores (Salvar Telemetria)");

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnLerSensores);

        // Área de saída
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(txtResultado);

        // Eventos
        btnCadastrar.addActionListener(e -> cadastrarMaquina());

        btnLerSensores.addActionListener(e -> {
            txtResultado.append("Sensores lidos com sucesso.\n");
        });

        JPanel topo = new JPanel(new BorderLayout(10, 10));
        topo.add(painelFormulario, BorderLayout.CENTER);
        topo.add(painelBotoes, BorderLayout.SOUTH);

        painelPrincipal.add(topo, BorderLayout.NORTH);
        painelPrincipal.add(scrollPane, BorderLayout.CENTER);

        add(painelPrincipal);
    }

    private void cadastrarMaquina() {

        String tipo = (String) cbTipoMaquina.getSelectedItem();
        String chassi = txtChassi.getText();
        String marca = txtMarca.getText();
        String forca = txtForcaTracao.getText();

        txtResultado.append("=== Máquina Cadastrada ===\n");
        txtResultado.append("Tipo: " + tipo + "\n");
        txtResultado.append("Chassi: " + chassi + "\n");
        txtResultado.append("Marca: " + marca + "\n");
        txtResultado.append("Força de Tração: " + forca + " Kg\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaProva::new);
    }
}