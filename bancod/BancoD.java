package bancod;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class BancoD {

    public static void main(String[] args) {
        try {
//Define qual o driver de conexão com o banco de dados
            Class.forName("org.postgresql.Driver");
//Estabelece uma conexão com o banco de dados,
//utilizando o dirver e a URL do banco, com o caminho, usuário e senha do banco de dados
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Produto", "postgres", "2627");
//Instancia um objeto Statement para executar instruções SQL no banco de dados. 
            Statement stm = con.createStatement();
//Instancia um objeto aluno para inserir no banco de dados
            Produto p = new Produto();
//seta o valor digitado pelo usuário no atributo Id do objeto alu.
            p.setId(Integer.parseInt(
                    JOptionPane.showInputDialog("Digite o ID:")));
//seta o valor digitado pelo usuário no atributo nome do objeto alu.
            p.setNome(JOptionPane.
                    showInputDialog("Digite o Nome do produto:"));
//seta o valor digitado pelo usuário no atributo ra do objeto alu.
            p.setValor(Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do produto:")));
            //Cria uma variavel do tipo String, com o valor correspondente a um insert do banco de dados,
            //concatenando os valores do objeto no values do insert.
            String sqlSalvar = "insert into produto (id, nome, valor) values ("
                    + p.getId() + ", '" + p.getNome() + "', '" + p.getValor() + "')";
//O Statement executa a String com o valor de insert, inserindo o registro no banco de dados
            stm.execute(sqlSalvar);
//Cria outra variavel String com um Select
            String sqlConsulta = "select * from produto";
//Executa o select no banco de dados retornando o resultado na variavel ResultSet rs.
            ResultSet rs = stm.executeQuery(sqlConsulta);
//Para cara resultado do banco de dados é impresso no console os valores do registro.
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + " - NOME :" + rs.getString("nome")
                        + " - VALOR :" + rs.getInt("valor"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
