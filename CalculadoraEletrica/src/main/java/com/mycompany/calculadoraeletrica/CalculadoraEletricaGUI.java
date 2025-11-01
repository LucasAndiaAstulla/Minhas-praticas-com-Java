package com.mycompany.calculadoraeletrica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraEletricaGUI {

    private JFrame frame;
    private JTextField correnteField;
    private JTextField resistenciaField;
    private JTextField valorField;
    private JTextField unidadeOrigemField;
    private JTextField unidadeDestinoField;
    private JLabel resultadoLabel;
    private JLabel mensagemLabel;

    public CalculadoraEletricaGUI() {
        frame = new JFrame("Calculadora Elétrica");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 600);
        frame.setLayout(new GridLayout(9, 2));
        
        JPanel mensagemPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        mensagemLabel = new JLabel("Insira dois valores para calcular a tensão:");
        mensagemPanel.add(mensagemLabel);
        
        
        correnteField = new JTextField();
        resistenciaField = new JTextField();
        valorField = new JTextField();
        unidadeOrigemField = new JTextField();
        unidadeDestinoField = new JTextField();
        resultadoLabel = new JLabel();

        frame.add(new JLabel("Corrente (A):"));
        frame.add(correnteField);
        frame.add(new JLabel("Resistência (Ω):"));
        frame.add(resistenciaField);
        frame.add(new JLabel("Valor a ser convertido:"));
        frame.add(valorField);
        frame.add(new JLabel("Unidade de origem (V, A, Ω, W):"));
        frame.add(unidadeOrigemField);
        frame.add(new JLabel("Unidade de destino (kV, mV, mA, µA, kΩ, MΩ, kW, mW):"));
        frame.add(unidadeDestinoField);

        JButton calcularTensaoButton = new JButton("Calcular Tensão");
        calcularTensaoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcularTensao();
            }
        });

        JButton converterUnidadeButton = new JButton("Converter Unidade");
        converterUnidadeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                converterUnidade();
            }
        });

        frame.add(calcularTensaoButton);
        frame.add(converterUnidadeButton);
        frame.add(resultadoLabel);

        frame.setVisible(true);
    }

    private void calcularTensao() {
        try {
            double corrente = Double.parseDouble(correnteField.getText());
            double resistencia = Double.parseDouble(resistenciaField.getText());
            double tensao = CalculadoraEletrica.calcularTensao(corrente, resistencia);
            resultadoLabel.setText("Tensão calculada: " + tensao + " V");
        } catch (NumberFormatException e) {
            resultadoLabel.setText("Por favor, insira valores válidos para corrente e resistência.");
        }
    }

    private void converterUnidade() {
        try {
            double valor = Double.parseDouble(valorField.getText());
            String unidadeOrigem = unidadeOrigemField.getText();
            String unidadeDestino = unidadeDestinoField.getText();
            double valorConvertido = CalculadoraEletrica.converterUnidade(valor, unidadeOrigem, unidadeDestino);
            resultadoLabel.setText(valor + " " + unidadeOrigem + " = " + valorConvertido + " " + unidadeDestino);
        } catch (NumberFormatException e) {
            resultadoLabel.setText("Por favor, insira um valor numérico válido.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                CalculadoraEletricaGUI calculadoraEletricaGUI = new CalculadoraEletricaGUI();
            }
        });
    }
}


