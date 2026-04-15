import javax.swing.*;
import java.awt.*;

public class Janela extends JFrame {

    private JTextField CampoNome;
    private JTextField CampoIdade;
    private JButton botaoVerificar;


    public Janela() {
        ConfigurarJanela();
        CriarComponentes();
    }

    private void ConfigurarJanela() {
        this.setTitle("Verificador de Idade");
        this.setSize(300, 300);
        this.setLayout(new FlowLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
    }

    private void CriarComponentes() {
        add(new JLabel("Digite seu nome: "));
        CampoNome = new JTextField(20);
        add(CampoNome);

        add(new JLabel("Digite sua idade:"));
        CampoIdade = new JTextField(20);
        add(CampoIdade);

        botaoVerificar = new JButton("Verificar sua idade");
        add(botaoVerificar);


        botaoVerificar.addActionListener(e -> {
            ExecutarLogica();
        });
    }

    private void ExecutarLogica() {
        String nome = CampoNome.getText();
        String textoIdade = CampoIdade.getText();

        try {

            int valorIdade = Integer.parseInt(textoIdade);

            if (valorIdade >= 18) {
                JOptionPane.showMessageDialog(this, "Parabéns " + nome + ", você é maior de idade!");
            } else {
                JOptionPane.showMessageDialog(this, "Ops " + nome + ", você ainda é menor de idade.");
            }
        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Erro: Digite apenas números na idade!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Janela().setVisible(true);
        });
    }
}