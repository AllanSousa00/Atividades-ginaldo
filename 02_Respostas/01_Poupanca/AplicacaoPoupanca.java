import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AplicacaoPoupanca extends JFrame implements ActionListener {
    JTextField txtJuros, txtAnos, txtDeposito;
    JLabel lblTotal;
    JButton btOk, btLimpar;

    public AplicacaoPoupanca() {
        setTitle("Poupex");
        setLayout(new GridLayout(5, 2, 5, 5));

        // aqui eu so fui colocando as caixinhas uma por uma
        add(new JLabel("Juros ao mes (%):"));
        txtJuros = new JTextField();
        add(txtJuros);

        add(new JLabel("Numero de anos:"));
        txtAnos = new JTextField();
        add(txtAnos);

        add(new JLabel("Deposito mensal:"));
        txtDeposito = new JTextField();
        add(txtDeposito);

        add(new JLabel("Total poupado:"));
        lblTotal = new JLabel("");
        add(lblTotal);

        btOk = new JButton("OK");
        btLimpar = new JButton("Limpar");
        btOk.addActionListener(this);
        btLimpar.addActionListener(this);

        add(btOk);
        add(btLimpar);

        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // se apertar limpar, zera tudo e finge que nada aconteceu
        if (e.getSource() == btLimpar) {
            txtJuros.setText("");
            txtAnos.setText("");
            txtDeposito.setText("");
            lblTotal.setText("");
        } else {
            try {
                // replace por causa da virgula, porque a gente usa 2,5 e o Java quer 2.5
                double juros = Double.parseDouble(txtJuros.getText().replace(",", "."));
                int anos = Integer.parseInt(txtAnos.getText());
                double deposito = Double.parseDouble(txtDeposito.getText().replace(",", "."));

                Poupanca p = new Poupanca(anos, juros, deposito);
                lblTotal.setText(String.format("R$ %.2f", p.calculaTotal()));
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Digite os valores corretamente.");
            }
        }
    }

    public static void main(String[] args) {
        new AplicacaoPoupanca();
    }
}
