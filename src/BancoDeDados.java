import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class BancoDeDados {
    private static String URL;
    private static String USUARIO;
    private static String SENHA;

    static {
        try (InputStream input = BancoDeDados.class.getClassLoader().getResourceAsStream("config.properties")) {
            Properties prop = new Properties();

            if (input == null) {
                throw new RuntimeException("Erro de leitura: config.properties não encontrado no classpath (pasta src).");
            }
            
            prop.load(input);

            // Chaves do PostgreSQL
            URL = prop.getProperty("DB_URL_PGSQL"); 
            USUARIO = prop.getProperty("DB_USER_PGSQL");
            SENHA = prop.getProperty("DB_PASS_PGSQL");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erro na leitura do config.properties: " + e.getMessage());
        }
    }

    public static Connection conectar() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexão com PostgreSQL realizada com sucesso!");
            return conexao;

        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC do PostgreSQL não encontrado: org.postgresql.Driver");

        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados PostgreSQL: " + e.getMessage());

        }
        return null;
    }
}