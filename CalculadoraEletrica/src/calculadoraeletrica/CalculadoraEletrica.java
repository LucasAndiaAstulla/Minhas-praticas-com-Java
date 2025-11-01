package calculadoraeletrica;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculadoraEletrica extends Application {

    private VBox resultBox;

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox();
        root.setSpacing(10);
        root.setPadding(new Insets(20));

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        Label labelTensao = new Label("Tensão (V):");
        TextField inputTensao = new TextField();

        Label labelCorrente = new Label("Corrente (A):");
        TextField inputCorrente = new TextField();

        Label labelResistencia = new Label("Resistência (Ω):");
        TextField inputResistencia = new TextField();

        Label labelPotencia = new Label("Potência (W):");
        TextField inputPotencia = new TextField();

        Button btnCalcular = new Button("Calcular");
        btnCalcular.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                try {
                    double tensao = Double.parseDouble(inputTensao.getText());
                    double corrente = Double.parseDouble(inputCorrente.getText());
                    double resistencia = Double.parseDouble(inputResistencia.getText());
                    double potencia = Double.parseDouble(inputPotencia.getText());

                    // Calculando e exibindo resultados
                    double resultadoTensao = calcularTensao(corrente, resistencia);
                    double resultadoCorrente = calcularCorrente(tensao, resistencia);
                    double resultadoResistencia = calcularResistencia(tensao, corrente);
                    double resultadoPotencia = calcularPotencia(tensao, corrente);
                    double resultadoPotenciaDissipada = calcularPotenciaDissipada(tensao, resistencia);

                    // Criando e configurando o VBox de resultados
                    resultBox.getChildren().clear(); // Limpa o VBox
                    Label resultadoLabel = new Label("Resultados:");
                    Label tensaoLabel = new Label("Tensão: " + resultadoTensao + " V");
                    Label correnteLabel = new Label("Corrente: " + resultadoCorrente + " A");
                    Label resistenciaLabel = new Label("Resistência: " + resultadoResistencia + " Ω");
                    Label potenciaLabel = new Label("Potência: " + resultadoPotencia + " W");
                    Label potenciaDissipadaLabel = new Label("Potência Dissipada: " + resultadoPotenciaDissipada + " W");
                    resultBox.getChildren().addAll(resultadoLabel, tensaoLabel, correnteLabel, resistenciaLabel, potenciaLabel, potenciaDissipadaLabel);
                } catch (NumberFormatException e) {
                    // Em caso de erro, exibe mensagem de erro
                    resultBox.getChildren().clear(); // Limpa o VBox
                    Label errorLabel = new Label("Entrada inválida. Certifique-se de que todos os campos são números.");
                    resultBox.getChildren().add(errorLabel);
                }
            }
        });

        gridPane.add(labelTensao, 0, 0);
        gridPane.add(inputTensao, 1, 0);
        gridPane.add(labelCorrente, 0, 1);
        gridPane.add(inputCorrente, 1, 1);
        gridPane.add(labelResistencia, 0, 2);
        gridPane.add(inputResistencia, 1, 2);
        gridPane.add(labelPotencia, 0, 3);
        gridPane.add(inputPotencia, 1, 3);
        gridPane.add(btnCalcular, 0, 4);

        // Inicializa o VBox de resultados
        resultBox = new VBox();
        root.getChildren().addAll(gridPane, resultBox);

        Scene scene = new Scene(root, 400, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Calculadora Elétrica");
        primaryStage.show();
    }

    // Métodos para cálculos

    // Método para calcular a tensão
    public static double calcularTensao(double corrente, double resistencia) {
        return corrente * resistencia;
    }

    // Método para calcular a corrente
    public static double calcularCorrente(double tensao, double resistencia) {
        return tensao / resistencia;
    }

    // Método para calcular a resistência
    public static double calcularResistencia(double tensao, double corrente) {
        return tensao / corrente;
    }

    // Método para calcular a potência elétrica
    public static double calcularPotencia(double tensao, double corrente) {
        return tensao * corrente;
    }

    // Método para calcular potência dissipada em resistor
    public static double calcularPotenciaDissipada(double tensao, double resistencia) {
        return Math.pow(tensao, 2) / resistencia;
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

    public static void main(String[] args) {
        launch(args);
    }
}





