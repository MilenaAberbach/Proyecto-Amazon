package DAOs;

import lib.DatabaseConnection;
import model.Admin;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {
    private Connection connection;

    public AdminDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public boolean insertar(Admin admin) {
        String sql = "INSERT INTO admins (id, nombre, email, password, nivel, fecha_creacion) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, admin.getId());
            stmt.setString(2, admin.getNombre());
            stmt.setString(3, admin.getEmail());
            stmt.setString(4, admin.getPassword());
            stmt.setString(5, admin.getNivel());
            stmt.setDate(6, new java.sql.Date(admin.getFechaCreacion().getTime()));
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar admin: " + e.getMessage());
            return false;
        }
    }

    public Admin buscarPorEmail(String email) {
        String sql = "SELECT * FROM admins WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Admin(
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getDate("fecha_creacion"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("nivel")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar admin: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Admin admin) {
        String sql = "UPDATE admins SET nombre = ?, email = ?, nivel = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, admin.getNombre());
            stmt.setString(2, admin.getEmail());
            stmt.setString(3, admin.getNivel());
            stmt.setString(4, admin.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar admin: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String id) {
        String sql = "DELETE FROM admins WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar admin: " + e.getMessage());
            return false;
        }
    }

    public List<Admin> listarTodos() {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admins";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                admins.add(new Admin(
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getDate("fecha_creacion"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("nivel")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar admins: " + e.getMessage());
        }
        return admins;
    }
}