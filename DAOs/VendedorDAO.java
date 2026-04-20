package DAOs;

import lib.DatabaseConnection;
import model.Vendedor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendedorDAO {
    private Connection connection;

    public VendedorDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public boolean insertar(Vendedor vendedor) {
        String sql = "INSERT INTO vendedores (id, nombre, email, password, razon_social, rating, fecha_creacion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, vendedor.getId());
            stmt.setString(2, vendedor.getNombre());
            stmt.setString(3, vendedor.getEmail());
            stmt.setString(4, vendedor.getPassword());
            stmt.setString(5, vendedor.getRazonSocial());
            stmt.setDouble(6, vendedor.getRating());
            stmt.setDate(7, new java.sql.Date(vendedor.getFechaCreacion().getTime()));
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar vendedor: " + e.getMessage());
            return false;
        }
    }

    public Vendedor buscarPorId(String id) {
        String sql = "SELECT * FROM vendedores WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Vendedor(
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getDate("fecha_creacion"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("razon_social")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar vendedor: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Vendedor vendedor) {
        String sql = "UPDATE vendedores SET nombre = ?, email = ?, razon_social = ?, rating = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, vendedor.getNombre());
            stmt.setString(2, vendedor.getEmail());
            stmt.setString(3, vendedor.getRazonSocial());
            stmt.setDouble(4, vendedor.getRating());
            stmt.setString(5, vendedor.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar vendedor: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String id) {
        String sql = "DELETE FROM vendedores WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar vendedor: " + e.getMessage());
            return false;
        }
    }

    public List<Vendedor> listarTodos() {
        List<Vendedor> vendedores = new ArrayList<>();
        String sql = "SELECT * FROM vendedores";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                vendedores.add(new Vendedor(
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getDate("fecha_creacion"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("razon_social")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar vendedores: " + e.getMessage());
        }
        return vendedores;
    }
}