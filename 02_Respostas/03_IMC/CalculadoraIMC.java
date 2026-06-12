import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculadoraIMC extends JFrame implements ActionListener {
    JTextField txtPeso, txtAltura;
    JLabel lblResultado;
    JButton btCalcular, btLimpar;

    public CalculadoraIMC() {
        setTitle("Calculo de IMC");
        setLayout(new GridLayout(4, 2, 5, 5));

        // tela simples mesmo, sem inventar moda
        add(new JLabel("Peso:"));
        txtPeso = new JTextField();
        add(txtPeso);

        add(new JLabel("Altura:"));
        txtAltura = new JTextField();
        add(txtAltura);

        add(new JLabel("Resultado:"));
        lblResultado = new JLabel("");
        add(lblResultado);

        btCalcular = new JButton("Calcular");
        btLimpar = new JButton("Limpar");
        btCalcular.addActionListener(this);
        btLimpar.addActionListener(this);

        add(btCalcular);
        add(btLimpar);

        setSize(350, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // limpar e bom porque sempre digito alguma coisa errada
        if (e.getSource() == btLimpar) {
            txtPeso.setText("");
            txtAltura.setText("");
            lblResultado.setText("");
        } else {
            try {
                double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));
                double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));
                // formula do IMC: peso dividido pela altura ao quadrado
                double imc = peso / (altura * altura);

                lblResultado.setText(String.format("%.2f - %s", imc, classificar(imc)));
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Digite peso e altura corretamente.");
            }
        }
    }

    public String classificar(double imc) {
        // essas faixas sao as mais usadas, deixei resumido pra nao virar novela
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Peso normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }

    public static void main(String[] args) {
        new CalculadoraIMC();
    }
}
