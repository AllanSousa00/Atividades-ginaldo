import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DisciplinaLP extends JFrame implements ActionListener {
    JLabel lblMensagem;
    JButton btMostrar;

    public DisciplinaLP() {
        setTitle("Atividade");
        setLayout(new FlowLayout());

        lblMensagem = new JLabel("");
        btMostrar = new JButton("Mostrar");
        btMostrar.addActionListener(this);

        add(lblMensagem);
        add(btMostrar);

        setSize(420, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // quando clicar, aparece a frase bonita da atividade
        lblMensagem.setText("DISCIPLINA DE LINGUAGEM DE PROGRAMACAO!!!");
    }

    public static void main(String[] args) {
        new DisciplinaLP();
    }
}
