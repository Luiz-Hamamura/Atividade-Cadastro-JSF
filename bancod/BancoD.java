package bancod;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class BancoD {

    public static void main(String[] args) {
        try {

            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Produto", "postgres", "2627");

            Statement stm = con.createStatement();
            Produto p = new Produto();
            p.setId(Integer.parseInt(
                    JOptionPane.showInputDialog("Digite o ID:")));
            p.setNome(JOptionPane.
                    showInputDialog("Digite o Nome do produto:"));
            p.setValor(Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do produto:")));
            String sqlSalvar = "insert into produto (id, nome, valor) values ("
                    + p.getId() + ", '" + p.getNome() + "', '" + p.getValor() + "')";
            stm.execute(sqlSalvar);
            String sqlConsulta = "select * from produto";
            ResultSet rs = stm.executeQuery(sqlConsulta);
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
