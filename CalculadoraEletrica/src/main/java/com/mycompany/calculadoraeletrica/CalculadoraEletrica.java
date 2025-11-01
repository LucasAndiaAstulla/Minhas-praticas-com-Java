package com.mycompany.calculadoraeletrica;

public class CalculadoraEletrica {

    // Método para calcular a tensão (V = I * R)
    public static double calcularTensao(double corrente, double resistencia) {
        return corrente * resistencia;
    }

    // Método para calcular a corrente (I = V / R)
    public static double calcularCorrente(double tensao, double resistencia) {
        return tensao / resistencia;
    }

    // Método para calcular a resistência (R = V / I)
    public static double calcularResistencia(double tensao, double corrente) {
        return tensao / corrente;
    }

    // Método para calcular a potência elétrica (P = V * I)
    public static double calcularPotencia(double tensao, double corrente) {
        return tensao * corrente;
    }

    // Método para calcular a potência dissipada em resistor (P = V^2 / R)
    public static double calcularPotenciaDissipada(double tensao, double resistencia) {
        return Math.pow(tensao, 2) / resistencia;
    }

    // Conversão de unidades elétricas
    public static double converterUnidade(double valor, String unidadeOrigem, String unidadeDestino) {
        switch (unidadeOrigem) {
            case "V":
                return converterTensao(valor, unidadeDestino);
            case "A":
                return converterCorrente(valor, unidadeDestino);
            case "Ω":
                return converterResistencia(valor, unidadeDestino);
            case "W":
                return converterPotencia(valor, unidadeDestino);
            default:
                System.out.println("Conversão de unidade não suportada.");
                return 0;
        }
    }

    // Conversão de tensão (Volts)
    private static double converterTensao(double valor, String unidadeDestino) {
        switch (unidadeDestino) {
            case "kV":
                return valor / 1000.0;
            case "mV":
                return valor * 1000.0;
            default:
                System.out.println("Conversão de tensão não suportada.");
                return 0;
        }
    }

    // Conversão de corrente (Ampéres)
    private static double converterCorrente(double valor, String unidadeDestino) {
        switch (unidadeDestino) {
            case "mA":
                return valor * 1000.0;
            case "µA":
                return valor * 1000000.0;
            default:
                System.out.println("Conversão de corrente não suportada.");
                return 0;
        }
    }

    // Conversão de resistência (Ω)
    private static double converterResistencia(double valor, String unidadeDestino) {
        switch (unidadeDestino) {
            case "Ω":
                return valor;
            case "kΩ":
                return valor / 1000.0;
            case "MΩ":
                return valor / 1000000.0;
            default:
                System.out.println("Conversão de resistência não suportada.");
                return 0;
        }
    }

    // Conversão de potência (Watts)
    private static double converterPotencia(double valor, String unidadeDestino) {
        switch (unidadeDestino) {
            case "W":
                return valor;
            case "kW":
                return valor / 1000.0;
            case "mW":
                return valor * 1000.0;
            default:
                System.out.println("Conversão de potência não suportada.");
                return 0;
        }
    }

}
