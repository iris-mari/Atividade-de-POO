import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoBanco {

    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String BANCO = "locadora_db";
    private static final String USUARIO = "root";
    private static final String SENHA = "Junin_2015";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL + BANCO, USUARIO, SENHA);
    }

    public static void criarBancoETabela() {
        // Cria o banco de dados se nao existir
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, SENHA);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + BANCO);
            System.out.println("Banco de dados '" + BANCO + "' verificado/criado com sucesso.");

        } catch (SQLException e) {
            System.out.println("Erro ao criar banco de dados: " + e.getMessage());
            return;
        }

        // Cria a tabela cliente se nao existir
        try (Connection conn = getConexao();
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS cliente ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "nome VARCHAR(100), "
                    + "cpf VARCHAR(14) UNIQUE, "
                    + "telefone VARCHAR(20), "
                    + "cnh VARCHAR(20)"
                    + ")";
            stmt.executeUpdate(sql);
            System.out.println("Tabela 'cliente' verificada/criada com sucesso.");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
