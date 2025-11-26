import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository { 

    public void adicionar(Cliente cliente) {
        String sql = "INSERT INTO Cliente (nome, cep, email, telefone) VALUES (?, ?, ?, ?)";
      
        try (Connection conn = BancoDeDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCep());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefone());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setId(rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao persistir novo cliente: " + e.getMessage());
        }
    }

    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM Cliente WHERE id = ?";
        try (Connection conn = BancoDeDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente(rs.getString("nome"),
                                            rs.getString("cep"),
                                            rs.getString("email"),
                                            rs.getString("telefone"));
                    c.setId(rs.getInt("id"));
                    return c;
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println("Erro na desserialização dos dados do cliente: " + ex.getMessage());
        }
        return null;
    }

    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cliente";
        try (Connection conn = BancoDeDados.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente(rs.getString("nome"),
                                        rs.getString("cep"),
                                        rs.getString("email"),
                                        rs.getString("telefone"));
                c.setId(rs.getInt("id"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println("Erro na desserialização de clientes: " + ex.getMessage());
        }
        return lista;
    }
}