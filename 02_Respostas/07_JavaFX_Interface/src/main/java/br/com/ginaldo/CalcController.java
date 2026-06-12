package br.com.ginaldo;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CalcController {

    @FXML
    private TextField num1;

    @FXML
    private TextField num2;

    @FXML
    private Label resultado;

    @FXML
    private void somar() {
        calcular("+");
    }

    @FXML
    private void subtrair() {
        calcular("-");
    }

    @FXML
    private void multiplicar() {
        calcular("*");
    }

    @FXML
    private void dividir() {
        calcular("/");
    }

    @FXML
    private void limpar() {
        // botao de arrependimento, porque numero errado aparece do nada kkk
        num1.clear();
        num2.clear();
        resultado.setText("Resultado: ");
        num1.requestFocus();
    }

    private void calcular(String operacao) {
        try {
            double a = lerNumero(num1);
            double b = lerNumero(num2);
            double valor;

            switch (operacao) {
                case "+":
                    valor = a + b;
                    break;
                case "-":
                    valor = a - b;
                    break;
                case "*":
                    valor = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        mostrarAviso("Nao da para dividir por zero.");
                        return;
                    }
                    valor = a / b;
                    break;
                default:
                    mostrarAviso("Operacao desconhecida.");
                    return;
            }

            resultado.setText(String.format("Resultado: %.2f", valor));
        } catch (NumberFormatException erro) {
            // se vier letra no meio da conta, o programa respira fundo e avisa
            mostrarAviso("Digite dois numeros validos.");
        }
    }

    private double lerNumero(TextField campo) {
        return Double.parseDouble(campo.getText().trim().replace(",", "."));
    }

    private void mostrarAviso(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Atencao");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
