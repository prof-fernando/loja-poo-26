package visao;

import controle.Banco;
import modelo.frete.Correios;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Programa extends JFrame {

    public Programa() throws Exception {
        setTitle(":: TechStore ::");
        //define o tamanho
        setSize(640, 480);
        // abre a janela no centro
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        desenharComponentes();
    }

    public void desenharComponentes() throws Exception {
        JLabel jlNome = new JLabel("Nome do cliente:");
        JTextField jtfNome = new JTextField(50);
        JButton btnCadastrar = new JButton("Cadastrar");

        JTable tabela = new JTable();
        String[] colunas = new String[]{"id", "descrição"};
        Object[] linhas = Banco.buscaFrete();
        DefaultTableModel modelo =
                new DefaultTableModel(colunas,linhas.length);
        for (int i = 0; i < linhas.length; i++) {
            modelo.addRow( (Object[]) linhas[i] );
        }


        tabela.setModel(modelo);
        JScrollPane scroll = new JScrollPane(tabela);

        // adiciona a tela
        JPanel painel = new JPanel();

        painel.add(jlNome);
        painel.add(jtfNome);
        painel.add(btnCadastrar);
        painel.add(scroll);

        getContentPane().add(painel);
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Correios c = new Correios();
                c.setNome(jtfNome.getText());
                try {
                    Banco.salvarFrete(c);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
                JOptionPane.showMessageDialog(
                        null, "Salvo com sucesso!");

            }
        });
    }

    public static void main(String[] args) throws Exception {
        new Programa().setVisible(true);
        Banco.conectar();
    }
}
