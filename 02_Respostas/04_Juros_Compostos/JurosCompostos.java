import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JurosCompostos extends JFrame implements ActionListener {
    JTextField txtCapital, txtTaxa, txtMeses;
    JLabel lblResultado;
    JButton btCalcular, btLimpar;

    public JurosCompostos() {
        setTitle("Juros Compostos");
        setLayout(new GridLayout(5, 2, 5, 5));

        // fiz parecido com o exemplo da aula, so mudando os campos
        add(new JLabel("Capital:"));
        txtCapital = new JTextField();
        add(txtCapital);

        add(new JLabel("Taxa mensal (%):"));
        txtTaxa = new JTextField();
        add(txtTaxa);

        add(new JLabel("Meses:"));
        txtMeses = new JTextField();
        add(txtMeses);

        add(new JLabel("Resultado:"));
        lblResultado = new JLabel("");
        add(lblResultado);

        btCalcular = new JButton("Calcular");
        btLimpar = new JButton("Limpar");
        btCalcular.addActionListener(this);
        btLimpar.addActionListener(this);

        add(btCalcular);
        add(btLimpar);

        setSize(380, 190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // esse botao salva quando a conta vai toda torta
        if (e.getSource() == btLimpar) {
            txtCapital.setText("");
            txtTaxa.setText("");
            txtMeses.setText("");
            lblResultado.setText("");
        } else {
            try {
                double capital = Double.parseDouble(txtCapital.getText().replace(",", "."));
                double taxa = Double.parseDouble(txtTaxa.getText().replace(",", ".")) / 100;
                int meses = Integer.parseInt(txtMeses.getText());

                // montante = capital * (1 + taxa) elevado ao tempo
                double montante = capital * Math.pow(1 + taxa, meses);
                lblResultado.setText(String.format("R$ %.2f", montante));
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Digite os valores corretamente.");
            }
        }
    }

    public static void main(String[] args) {
        new JurosCompostos();
    }
}
