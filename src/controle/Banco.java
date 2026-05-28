package controle;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Classe utilitaria que realiza operacoes com banco de dados
 */
public class Banco {
     private static Connection conexao;

    public static Connection conectar() throws Exception {
        if(conexao == null){
            // carregar o driver
            Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://localhost:5432/poo";
            String usuario = "postgres";
            String senha = "postgres";
            conexao = DriverManager.getConnection(url, usuario, senha);
        }
        return conexao;
    }
public static  void  desconectar() throws Exception {
        conexao.close();
}
}
