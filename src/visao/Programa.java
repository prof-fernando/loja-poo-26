package visao;

import controle.Banco;

import javax.swing.*;
import java.awt.*;

public class Programa extends JFrame {

    public Programa() {
        setTitle(":: TechStore ::");
        //define o tamanho
        setSize(640, 480);
        // abre a janela no centro
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        desenharComponentes();
    }

    public void desenharComponentes(){
        JLabel jlNome = new JLabel("Nome do cliente:");
        JTextField jtfNome = new JTextField(50);
        // adiciona a tela
        getContentPane().add(jlNome);
        getContentPane().add(jtfNome);
    }

    public static void main(String[] args) throws Exception {
        new Programa().setVisible(true);
        Banco.conectar();
    }
}
