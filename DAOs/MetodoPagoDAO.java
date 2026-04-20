package DAOs;

import lib.DatabaseConnection;
import model.MetodoPago;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetodoPagoDAO {
    private Connection connection;

    public MetodoPagoDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public boolean insertar(MetodoPago metodoPago) {
        String sql = "INSERT INTO metodos_pago (id_metodo, tipo, alias, fecha_creacion, es_activo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, metodoPago.getIdMetodo());
            stmt.setString(2, metodoPago.getTipo());
            stmt.setString(3, metodoPago.getAlias());
            stmt.setDate(4, new java.sql.Date(metodoPago.getFechaCreacion().getTime()));
            stmt.setBoolean(5, metodoPago.isEsActivo());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar método de pago: " + e.getMessage());
            return false;
        }
    }

    public MetodoPago buscarPorId(String id) {
        String sql = "SELECT * FROM metodos_pago WHERE id_metodo = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new MetodoPago(
                    rs.getString("id_metodo"),
                    rs.getString("tipo"),
                    rs.getString("alias"),
                    rs.getDate("fecha_creacion")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar método de pago: " + e.getMessage());
        }
        return null;
    }

    public List<MetodoPago> listarTodos() {
        List<MetodoPago> metodosPago = new ArrayList<>();
        String sql = "SELECT * FROM metodos_pago";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                metodosPago.add(new MetodoPago(
                    rs.getString("id_metodo"),
                    rs.getString("tipo"),
                    rs.getString("alias"),
                    rs.getDate("fecha_creacion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar métodos de pago: " + e.getMessage());
        }
        return metodosPago;
    }

    public boolean eliminar(String id) {
        String sql = "DELETE FROM metodos_pago WHERE id_metodo = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar método de pago: " + e.getMessage());
            return false;
        }
    }
}